package com.acme.finance.taxops.provision.provisionpreference;

import java.util.List;

public record TieredRollingProvisionPreferenceAdjuster(
        List<Double> bounds,
        List<Double> rates) implements RollingProvisionPreferenceModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(RollingProvisionPreference item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
