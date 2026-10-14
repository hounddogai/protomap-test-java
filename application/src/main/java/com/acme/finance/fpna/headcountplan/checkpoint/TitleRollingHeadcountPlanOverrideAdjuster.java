package com.acme.finance.fpna.headcountplan.checkpoint;

import java.util.Map;

public record TitleRollingHeadcountPlanOverrideAdjuster(
        Map<String, Double> factors) implements RollingHeadcountPlanOverrideAdjuster {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(RollingHeadcountPlanOverride item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
