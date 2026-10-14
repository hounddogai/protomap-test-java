package com.acme.finance.fpna.planversion.recorditem;

import java.util.Map;

public record TitlePlanVersionRecordAdjuster(Map<String, Double> factors) implements PlanVersionRecordAdjuster {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(PlanVersionRecord item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
