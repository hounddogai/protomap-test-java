package com.acme.finance.fpna.driver.tier;

import java.util.List;

public record TieredPrimaryDriverOverrideAdjuster(
        List<Double> bounds,
        List<Double> rates) implements PrimaryDriverOverrideAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(PrimaryDriverOverride item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
