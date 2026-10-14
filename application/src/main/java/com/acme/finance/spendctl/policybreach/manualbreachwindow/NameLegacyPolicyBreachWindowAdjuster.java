package com.acme.finance.spendctl.policybreach.manualbreachwindow;

import java.util.Map;

public record NameLegacyPolicyBreachWindowAdjuster(
        Map<String, Double> factors) implements LegacyPolicyBreachWindowAdjuster {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(LegacyPolicyBreachWindow item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
