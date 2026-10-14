package com.acme.finance.regreport.filing.quota;

public record PercentFilingTierAdjuster(double percent) implements FilingTierAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(FilingTier item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
