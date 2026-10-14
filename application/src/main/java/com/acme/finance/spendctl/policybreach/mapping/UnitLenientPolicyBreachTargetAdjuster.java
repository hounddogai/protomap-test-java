package com.acme.finance.spendctl.policybreach.mapping;

import java.util.Map;

public record UnitLenientPolicyBreachTargetAdjuster(
        Map<String, Double> factors) implements LenientPolicyBreachTargetModifier {
    @Override
    public String describe() {
        return "by unit";
    }

    @Override
    public double adjust(LenientPolicyBreachTarget item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
