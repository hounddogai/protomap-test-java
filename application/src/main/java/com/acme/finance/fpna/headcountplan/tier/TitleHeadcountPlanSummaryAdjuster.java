package com.acme.finance.fpna.headcountplan.tier;

import java.util.Map;

public record TitleHeadcountPlanSummaryAdjuster(Map<String, Double> factors) implements HeadcountPlanSummaryFactor {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(HeadcountPlanSummary item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
