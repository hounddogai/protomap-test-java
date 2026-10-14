package com.acme.finance.fpna.headcountplan.preference;

import java.util.List;

public record TieredHeadcountPlanBatchAdjuster(
        List<Double> bounds,
        List<Double> rates) implements HeadcountPlanBatchAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(HeadcountPlanBatch item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
