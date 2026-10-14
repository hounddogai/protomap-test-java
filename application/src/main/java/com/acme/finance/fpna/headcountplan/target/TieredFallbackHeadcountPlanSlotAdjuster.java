package com.acme.finance.fpna.headcountplan.target;

import java.util.List;

public record TieredFallbackHeadcountPlanSlotAdjuster(
        List<Double> bounds,
        List<Double> rates) implements FallbackHeadcountPlanSlotFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(FallbackHeadcountPlanSlot item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
