package com.acme.finance.leasing.rightofuse.rollup;

import java.util.List;

public record TieredRightOfUseRollupAdjuster(
        List<Double> bounds,
        List<Double> rates) implements RightOfUseRollupAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(RightOfUseRollup item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
