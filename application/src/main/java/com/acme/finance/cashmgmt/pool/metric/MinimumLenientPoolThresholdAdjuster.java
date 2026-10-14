package com.acme.finance.cashmgmt.pool.metric;

public record MinimumLenientPoolThresholdAdjuster(double minimum) implements LenientPoolThresholdModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(LenientPoolThreshold item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
