package com.acme.finance.taxops.provision.provisionthreshold;

import java.util.List;

public record TieredStrictProvisionThresholdAdjuster(
        List<Double> bounds,
        List<Double> rates) implements StrictProvisionThresholdFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(StrictProvisionThreshold item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
