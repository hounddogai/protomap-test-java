package com.acme.finance.fpna.allocation.rollup;

import java.util.List;

public record TieredManualAllocationOverrideAdjuster(
        List<Double> bounds,
        List<Double> rates) implements ManualAllocationOverrideAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(ManualAllocationOverride item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
