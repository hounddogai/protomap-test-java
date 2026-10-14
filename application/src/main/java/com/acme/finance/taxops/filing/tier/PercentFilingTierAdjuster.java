package com.acme.finance.taxops.filing.tier;

public record PercentFilingTierAdjuster(double percent) implements FilingTierFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(FilingTier item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
