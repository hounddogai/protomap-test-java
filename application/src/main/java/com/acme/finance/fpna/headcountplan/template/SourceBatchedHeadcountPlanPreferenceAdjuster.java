package com.acme.finance.fpna.headcountplan.template;

import java.util.Map;

public record SourceBatchedHeadcountPlanPreferenceAdjuster(
        Map<String, Double> factors) implements BatchedHeadcountPlanPreferenceFactor {
    @Override
    public String describe() {
        return "by source";
    }

    @Override
    public double adjust(BatchedHeadcountPlanPreference item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
