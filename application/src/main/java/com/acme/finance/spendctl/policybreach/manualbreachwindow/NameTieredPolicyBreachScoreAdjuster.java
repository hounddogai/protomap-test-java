package com.acme.finance.spendctl.policybreach.manualbreachwindow;

import java.util.Map;

public record NameTieredPolicyBreachScoreAdjuster(
        Map<String, Double> factors) implements TieredPolicyBreachScoreAdjuster {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(TieredPolicyBreachScore item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
