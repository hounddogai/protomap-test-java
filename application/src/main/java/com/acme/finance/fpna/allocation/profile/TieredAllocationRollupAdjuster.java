package com.acme.finance.fpna.allocation.profile;

import java.util.List;

public record TieredAllocationRollupAdjuster(
        List<Double> bounds,
        List<Double> rates) implements AllocationRollupModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(AllocationRollup item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
