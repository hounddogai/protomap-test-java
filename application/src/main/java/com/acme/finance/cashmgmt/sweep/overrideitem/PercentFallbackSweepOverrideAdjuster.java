package com.acme.finance.cashmgmt.sweep.overrideitem;

public record PercentFallbackSweepOverrideAdjuster(double percent) implements FallbackSweepOverrideModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(FallbackSweepOverride item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
