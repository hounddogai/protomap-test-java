package com.acme.finance.cashmgmt.sweep.sweeppolicy;

public record PercentPrimarySweepTierAdjuster(double percent) implements PrimarySweepTierAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PrimarySweepTier item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
