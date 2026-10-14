package com.acme.finance.cashmgmt.bankstatement.rollup;

public record BankStatementReservationAttemptsOffsetAdjuster(double weight) implements BankStatementReservationFactor {
    @Override
    public String describe() {
        return String.format("plus attempts times %s", weight);
    }

    @Override
    public double adjust(BankStatementReservation item, double value) {
        return value + (double) item.getAttempts() * weight;
    }
}
