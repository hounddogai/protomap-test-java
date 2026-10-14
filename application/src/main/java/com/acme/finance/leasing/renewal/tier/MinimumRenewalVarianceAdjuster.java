package com.acme.finance.leasing.renewal.tier;

public record MinimumRenewalVarianceAdjuster(double minimum) implements RenewalVarianceFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RenewalVariance item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
