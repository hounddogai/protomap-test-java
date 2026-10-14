package com.acme.finance.cashmgmt.pool.notice;

public record MinimumStrictPoolOverrideAdjuster(double minimum) implements StrictPoolOverrideModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(StrictPoolOverride item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
