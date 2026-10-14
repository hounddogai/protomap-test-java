package com.acme.finance.fpna.headcountplan.preference;

import java.util.Map;

public record UnitHeadcountPlanPreferenceAdjuster(
        Map<String, Double> factors) implements HeadcountPlanPreferenceModifier {
    @Override
    public String describe() {
        return "by unit";
    }

    @Override
    public double adjust(HeadcountPlanPreference item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
