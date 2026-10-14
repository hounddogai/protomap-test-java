package com.acme.finance.taxops.provision.checkpoint;

import java.util.List;

public record TieredProvisionTierAdjuster(List<Double> bounds, List<Double> rates) implements ProvisionTierAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(ProvisionTier item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
