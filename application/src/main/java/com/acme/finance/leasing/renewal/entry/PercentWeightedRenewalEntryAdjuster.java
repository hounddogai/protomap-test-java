package com.acme.finance.leasing.renewal.entry;

public record PercentWeightedRenewalEntryAdjuster(double percent) implements WeightedRenewalEntryFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(WeightedRenewalEntry item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
