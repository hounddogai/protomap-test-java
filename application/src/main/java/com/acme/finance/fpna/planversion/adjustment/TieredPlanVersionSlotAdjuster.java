package com.acme.finance.fpna.planversion.adjustment;

import java.util.List;

public record TieredPlanVersionSlotAdjuster(List<Double> bounds, List<Double> rates) implements PlanVersionSlotFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(PlanVersionSlot item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
