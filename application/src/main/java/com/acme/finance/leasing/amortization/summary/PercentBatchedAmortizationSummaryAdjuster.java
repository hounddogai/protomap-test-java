package com.acme.finance.leasing.amortization.summary;

public record PercentBatchedAmortizationSummaryAdjuster(double percent) implements BatchedAmortizationSummaryAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(BatchedAmortizationSummary item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
