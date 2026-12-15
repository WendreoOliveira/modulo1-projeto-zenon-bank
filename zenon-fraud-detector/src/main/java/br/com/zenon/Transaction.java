package br.com.zenon;

import java.math.BigDecimal;
import java.util.Objects;
import java.util.stream.Stream;

public record Transaction(int step, TransactionType type, BigDecimal amount, TransactionCustomer origin,
                          TransactionCustomer recipient, boolean isFraud, boolean isFlaggedFraud) {
    public Transaction{
        Objects.requireNonNull(type);
        Objects.requireNonNull(amount);
        Objects.requireNonNull(origin);
        Objects.requireNonNull(recipient);

        if(step <= 0) throw new IllegalArgumentException("O valor de step deve ser positivo: " + step);
        if(amount.signum() < 0)  throw new IllegalArgumentException("O valor de amount deve ser positivo ou zero: " + amount);
    }

    public static Stream<Transaction> stream() {
        return null;
    }
}
