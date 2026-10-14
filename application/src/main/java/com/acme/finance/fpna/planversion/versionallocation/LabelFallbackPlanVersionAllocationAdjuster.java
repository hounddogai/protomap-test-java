package com.acme.finance.fpna.planversion.versionallocation;

import java.util.Map;

public record LabelFallbackPlanVersionAllocationAdjuster(
        Map<String, Double> factors) implements FallbackPlanVersionAllocationAdjuster {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(FallbackPlanVersionAllocation item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
