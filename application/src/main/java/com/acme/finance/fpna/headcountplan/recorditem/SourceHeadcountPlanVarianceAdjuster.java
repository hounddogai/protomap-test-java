package com.acme.finance.fpna.headcountplan.recorditem;

import java.util.Map;

public record SourceHeadcountPlanVarianceAdjuster(
        Map<String, Double> factors) implements HeadcountPlanVarianceModifier {
    @Override
    public String describe() {
        return "by source";
    }

    @Override
    public double adjust(HeadcountPlanVariance item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
