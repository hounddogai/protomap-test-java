package com.acme.finance.fpna.headcountplan.planbundle;

import java.util.Map;

public record TitlePrimaryHeadcountPlanCheckpointAdjuster(
        Map<String, Double> factors) implements PrimaryHeadcountPlanCheckpointStep {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(PrimaryHeadcountPlanCheckpoint item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
