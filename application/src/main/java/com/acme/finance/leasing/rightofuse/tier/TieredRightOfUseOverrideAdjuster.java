package com.acme.finance.leasing.rightofuse.tier;

import java.util.List;

public record TieredRightOfUseOverrideAdjuster(
        List<Double> bounds,
        List<Double> rates) implements RightOfUseOverrideModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(RightOfUseOverride item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
