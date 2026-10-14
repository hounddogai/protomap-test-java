package com.acme.finance.taxops.provision.provisionthreshold;

public record MinimumWeightedProvisionTierAdjuster(double minimum) implements WeightedProvisionTierAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(WeightedProvisionTier item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
