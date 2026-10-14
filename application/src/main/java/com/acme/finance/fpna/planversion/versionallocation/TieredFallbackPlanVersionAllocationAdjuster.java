package com.acme.finance.fpna.planversion.versionallocation;

import java.util.List;

public record TieredFallbackPlanVersionAllocationAdjuster(
        List<Double> bounds,
        List<Double> rates) implements FallbackPlanVersionAllocationAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(FallbackPlanVersionAllocation item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
