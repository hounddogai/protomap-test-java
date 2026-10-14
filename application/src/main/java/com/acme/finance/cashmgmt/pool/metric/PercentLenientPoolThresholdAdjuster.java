package com.acme.finance.cashmgmt.pool.metric;

public record PercentLenientPoolThresholdAdjuster(double percent) implements LenientPoolThresholdModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(LenientPoolThreshold item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
