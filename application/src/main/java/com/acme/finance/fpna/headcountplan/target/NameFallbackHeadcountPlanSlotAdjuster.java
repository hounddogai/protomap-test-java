package com.acme.finance.fpna.headcountplan.target;

import java.util.Map;

public record NameFallbackHeadcountPlanSlotAdjuster(
        Map<String, Double> factors) implements FallbackHeadcountPlanSlotFactor {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(FallbackHeadcountPlanSlot item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
