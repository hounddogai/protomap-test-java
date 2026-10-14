package com.acme.finance.investor.capitalcall.window;

import java.util.Map;

public record TitleAdaptiveCapitalCallWindowAdjuster(
        Map<String, Double> factors) implements AdaptiveCapitalCallWindowModifier {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(AdaptiveCapitalCallWindow item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
