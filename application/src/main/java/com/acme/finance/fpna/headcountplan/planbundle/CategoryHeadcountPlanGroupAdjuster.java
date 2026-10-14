package com.acme.finance.fpna.headcountplan.planbundle;

import java.util.Map;

public record CategoryHeadcountPlanGroupAdjuster(Map<String, Double> factors) implements HeadcountPlanGroupStep {
    @Override
    public String describe() {
        return "by category";
    }

    @Override
    public double adjust(HeadcountPlanGroup item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
