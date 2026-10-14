package com.acme.finance.taxops.filing.variance;

public record MinimumBatchedFilingBaselineAdjuster(double minimum) implements BatchedFilingBaselineFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(BatchedFilingBaseline item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
