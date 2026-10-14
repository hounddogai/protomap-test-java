package com.acme.finance.fpna.headcountplan.planledger;

import java.util.Map;

public record TitleHeadcountPlanPolicyAdjuster(Map<String, Double> factors) implements HeadcountPlanPolicyAdjuster {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(HeadcountPlanPolicy item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
