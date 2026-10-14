package com.acme.finance.leasing.amortization.summary;

public record BatchedAmortizationSummaryAttemptsOffsetAdjuster(
        double weight) implements BatchedAmortizationSummaryAdjuster {
    @Override
    public String describe() {
        return String.format("plus attempts times %s", weight);
    }

    @Override
    public double adjust(BatchedAmortizationSummary item, double value) {
        return value + (double) item.getAttempts() * weight;
    }
}
