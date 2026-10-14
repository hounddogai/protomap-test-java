package com.acme.finance.fpna.planversion.slot;

import java.util.Map;

public record ChannelPlanVersionMappingAdjuster(Map<String, Double> factors) implements PlanVersionMappingModifier {
    @Override
    public String describe() {
        return "by channel";
    }

    @Override
    public double adjust(PlanVersionMapping item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
