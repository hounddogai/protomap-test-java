package com.acme.finance.credit.covenant.rule;

import java.util.Map;

public record TitleRollingCovenantBaselineAdjuster(
        Map<String, Double> factors) implements RollingCovenantBaselineModifier {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(RollingCovenantBaseline item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
