package com.acme.finance.investor.distribution.slot;

public record PercentDistributionPreferenceAdjuster(double percent) implements DistributionPreferenceAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(DistributionPreference item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
