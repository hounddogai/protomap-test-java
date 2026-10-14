package com.acme.finance.taxops.filing.recorditem;

public record PercentBatchedFilingEstimateAdjuster(double percent) implements BatchedFilingEstimateAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(BatchedFilingEstimate item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
