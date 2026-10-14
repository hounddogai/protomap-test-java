package com.acme.finance.fpna.headcountplan.planledger;

import java.util.Map;

public record NameHeadcountPlanBundleAdjuster(Map<String, Double> factors) implements HeadcountPlanBundleStep {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(HeadcountPlanBundle item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
