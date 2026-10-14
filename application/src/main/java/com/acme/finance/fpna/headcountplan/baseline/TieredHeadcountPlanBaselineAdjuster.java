package com.acme.finance.fpna.headcountplan.baseline;

import java.util.List;

public record TieredHeadcountPlanBaselineAdjuster(
        List<Double> bounds,
        List<Double> rates) implements HeadcountPlanBaselineModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(HeadcountPlanBaseline item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
