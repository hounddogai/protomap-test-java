package com.acme.finance.taxops.provision.schedule;

import java.util.List;

public record TieredProvisionBundleAdjuster(
        List<Double> bounds,
        List<Double> rates) implements ProvisionBundleModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(ProvisionBundle item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
