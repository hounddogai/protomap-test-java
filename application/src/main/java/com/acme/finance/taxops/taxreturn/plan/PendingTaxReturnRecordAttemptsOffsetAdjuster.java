package com.acme.finance.taxops.taxreturn.plan;

public record PendingTaxReturnRecordAttemptsOffsetAdjuster(double weight) implements PendingTaxReturnRecordStep {
    @Override
    public String describe() {
        return String.format("plus attempts times %s", weight);
    }

    @Override
    public double adjust(PendingTaxReturnRecord item, double value) {
        return value + (double) item.getAttempts() * weight;
    }
}
