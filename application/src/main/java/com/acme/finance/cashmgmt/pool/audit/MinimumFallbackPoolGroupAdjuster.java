package com.acme.finance.cashmgmt.pool.audit;

public record MinimumFallbackPoolGroupAdjuster(double minimum) implements FallbackPoolGroupModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(FallbackPoolGroup item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
