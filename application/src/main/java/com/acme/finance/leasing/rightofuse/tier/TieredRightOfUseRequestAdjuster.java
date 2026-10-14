package com.acme.finance.leasing.rightofuse.tier;

import java.util.List;

public record TieredRightOfUseRequestAdjuster(
        List<Double> bounds,
        List<Double> rates) implements RightOfUseRequestAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(RightOfUseRequest item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
