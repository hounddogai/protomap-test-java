package com.acme.finance.fpna.planversion.slot;

import java.util.List;

public record TieredBatchedPlanVersionSlotAdjuster(
        List<Double> bounds,
        List<Double> rates) implements BatchedPlanVersionSlotAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(BatchedPlanVersionSlot item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
