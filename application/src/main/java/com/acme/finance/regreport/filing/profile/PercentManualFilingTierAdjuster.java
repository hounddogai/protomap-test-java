package com.acme.finance.regreport.filing.profile;

public record PercentManualFilingTierAdjuster(double percent) implements ManualFilingTierAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ManualFilingTier item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
