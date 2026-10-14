package com.acme.finance.fpna.variance.recorditem;

public record MinimumVariancePolicyAdjuster(double minimum) implements VariancePolicyAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(VariancePolicy item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
