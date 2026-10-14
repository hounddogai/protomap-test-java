package com.acme.finance.fpna.planversion.policy;

import java.util.Map;

public record NameAdaptivePlanVersionRuleAdjuster(
        Map<String, Double> factors) implements AdaptivePlanVersionRuleModifier {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(AdaptivePlanVersionRule item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
