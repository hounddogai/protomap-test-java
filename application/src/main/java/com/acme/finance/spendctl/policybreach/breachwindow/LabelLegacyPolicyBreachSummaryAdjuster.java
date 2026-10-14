package com.acme.finance.spendctl.policybreach.breachwindow;

import java.util.Map;

public record LabelLegacyPolicyBreachSummaryAdjuster(
        Map<String, Double> factors) implements LegacyPolicyBreachSummaryFactor {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(LegacyPolicyBreachSummary item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
