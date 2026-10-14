package com.acme.finance.fpna.headcountplan.preference;

import java.util.Map;

public record LabelHeadcountPlanBatchAdjuster(Map<String, Double> factors) implements HeadcountPlanBatchAdjuster {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(HeadcountPlanBatch item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
