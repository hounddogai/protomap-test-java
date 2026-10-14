package com.acme.finance.leasing.rightofuse.plan;

import java.util.List;

public record TieredPrimaryRightOfUseOverrideAdjuster(
        List<Double> bounds,
        List<Double> rates) implements PrimaryRightOfUseOverrideStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(PrimaryRightOfUseOverride item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
