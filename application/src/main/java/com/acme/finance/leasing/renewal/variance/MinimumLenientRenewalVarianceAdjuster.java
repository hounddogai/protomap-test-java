package com.acme.finance.leasing.renewal.variance;

public record MinimumLenientRenewalVarianceAdjuster(double minimum) implements LenientRenewalVarianceFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(LenientRenewalVariance item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
