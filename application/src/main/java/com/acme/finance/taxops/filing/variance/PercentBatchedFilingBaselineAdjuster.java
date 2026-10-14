package com.acme.finance.taxops.filing.variance;

public record PercentBatchedFilingBaselineAdjuster(double percent) implements BatchedFilingBaselineFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(BatchedFilingBaseline item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
