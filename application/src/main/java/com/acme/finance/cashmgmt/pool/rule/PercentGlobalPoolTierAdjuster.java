package com.acme.finance.cashmgmt.pool.rule;

public record PercentGlobalPoolTierAdjuster(double percent) implements GlobalPoolTierModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(GlobalPoolTier item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
