package com.acme.finance.closeops.accrual.notice;

public record AccrualWindowAttemptsOffsetAdjuster(double weight) implements AccrualWindowStep {
    @Override
    public String describe() {
        return String.format("plus attempts times %s", weight);
    }

    @Override
    public double adjust(AccrualWindow item, double value) {
        return value + (double) item.getAttempts() * weight;
    }
}
