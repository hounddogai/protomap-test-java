package com.acme.finance.fpna.variance.cycle;

public record MinimumVarianceRollupAdjuster(double minimum) implements VarianceRollupStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(VarianceRollup item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
