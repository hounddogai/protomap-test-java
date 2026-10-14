package com.acme.finance.fpna.headcountplan.claim;

import java.util.Map;

public record UnitFallbackHeadcountPlanSummaryAdjuster(
        Map<String, Double> factors) implements FallbackHeadcountPlanSummaryModifier {
    @Override
    public String describe() {
        return "by unit";
    }

    @Override
    public double adjust(FallbackHeadcountPlanSummary item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
