package com.acme.finance.cashmgmt.pool.threshold;

public record MinimumWeightedPoolTemplateAdjuster(double minimum) implements WeightedPoolTemplateAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(WeightedPoolTemplate item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
