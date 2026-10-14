package com.acme.finance.investor.distribution.distributionmanifest;

public record PercentDistributionEntryAdjuster(double percent) implements DistributionEntryModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(DistributionEntry item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
