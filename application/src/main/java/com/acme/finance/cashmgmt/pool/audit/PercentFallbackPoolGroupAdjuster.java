package com.acme.finance.cashmgmt.pool.audit;

public record PercentFallbackPoolGroupAdjuster(double percent) implements FallbackPoolGroupModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(FallbackPoolGroup item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
