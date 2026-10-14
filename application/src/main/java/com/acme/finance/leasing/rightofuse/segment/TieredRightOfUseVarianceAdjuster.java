package com.acme.finance.leasing.rightofuse.segment;

import java.util.List;

public record TieredRightOfUseVarianceAdjuster(
        List<Double> bounds,
        List<Double> rates) implements RightOfUseVarianceModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(RightOfUseVariance item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
