package com.acme.finance.fpna.variance.metric;

public record MinimumVarianceTierAdjuster(double minimum) implements VarianceTierFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(VarianceTier item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
