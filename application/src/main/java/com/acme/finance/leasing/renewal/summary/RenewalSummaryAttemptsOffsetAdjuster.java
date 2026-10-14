package com.acme.finance.leasing.renewal.summary;

public record RenewalSummaryAttemptsOffsetAdjuster(double weight) implements RenewalSummaryAdjuster {
    @Override
    public String describe() {
        return String.format("plus attempts times %s", weight);
    }

    @Override
    public double adjust(RenewalSummary item, double value) {
        return value + (double) item.getAttempts() * weight;
    }
}
