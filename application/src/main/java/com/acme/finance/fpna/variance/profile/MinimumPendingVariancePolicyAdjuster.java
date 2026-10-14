package com.acme.finance.fpna.variance.profile;

public record MinimumPendingVariancePolicyAdjuster(double minimum) implements PendingVariancePolicyFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PendingVariancePolicy item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
