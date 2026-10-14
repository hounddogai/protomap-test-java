package com.acme.finance.fpna.headcountplan.draft;

import java.util.Map;

public record SourceRegionalHeadcountPlanGroupAdjuster(
        Map<String, Double> factors) implements RegionalHeadcountPlanGroupFactor {
    @Override
    public String describe() {
        return "by source";
    }

    @Override
    public double adjust(RegionalHeadcountPlanGroup item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
