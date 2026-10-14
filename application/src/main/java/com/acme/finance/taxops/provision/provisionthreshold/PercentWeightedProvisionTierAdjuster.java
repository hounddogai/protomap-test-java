package com.acme.finance.taxops.provision.provisionthreshold;

public record PercentWeightedProvisionTierAdjuster(double percent) implements WeightedProvisionTierAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(WeightedProvisionTier item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
