package com.acme.finance.leasing.renewal.tier;

public record MinimumRenewalBatchAdjuster(double minimum) implements RenewalBatchFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RenewalBatch item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
