package com.acme.finance.credit.covenant.preference;

public record PercentManualCovenantTierAdjuster(double percent) implements ManualCovenantTierAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ManualCovenantTier item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
