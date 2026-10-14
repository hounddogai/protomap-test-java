package com.acme.finance.fpna.allocation.rollup;

import java.util.Map;

public record LabelTieredAllocationRollupAdjuster(Map<String, Double> factors) implements TieredAllocationRollupFactor {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(TieredAllocationRollup item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
