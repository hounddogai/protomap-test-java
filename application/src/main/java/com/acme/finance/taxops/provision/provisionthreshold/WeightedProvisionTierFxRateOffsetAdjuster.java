package com.acme.finance.taxops.provision.provisionthreshold;

public record WeightedProvisionTierFxRateOffsetAdjuster(double weight) implements WeightedProvisionTierAdjuster {
    @Override
    public String describe() {
        return String.format("plus fx rate times %s", weight);
    }

    @Override
    public double adjust(WeightedProvisionTier item, double value) {
        return value + item.getFxRate() * weight;
    }
}
