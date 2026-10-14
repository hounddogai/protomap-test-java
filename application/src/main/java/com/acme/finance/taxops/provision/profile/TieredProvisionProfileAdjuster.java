package com.acme.finance.taxops.provision.profile;

import java.util.List;

public record TieredProvisionProfileAdjuster(
        List<Double> bounds,
        List<Double> rates) implements ProvisionProfileFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(ProvisionProfile item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
