package com.acme.finance.taxops.provision.provisionthreshold;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingWeightedProvisionTierAdjuster(double step) implements WeightedProvisionTierAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(WeightedProvisionTier item, double value) {
        return Numbers.roundTo(value, step);
    }
}
