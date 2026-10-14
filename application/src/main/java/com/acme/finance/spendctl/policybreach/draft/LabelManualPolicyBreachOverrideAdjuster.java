package com.acme.finance.spendctl.policybreach.draft;

import java.util.Map;

public record LabelManualPolicyBreachOverrideAdjuster(
        Map<String, Double> factors) implements ManualPolicyBreachOverrideAdjuster {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(ManualPolicyBreachOverride item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
