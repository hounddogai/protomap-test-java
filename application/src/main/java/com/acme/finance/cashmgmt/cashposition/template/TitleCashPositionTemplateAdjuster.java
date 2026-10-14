package com.acme.finance.cashmgmt.cashposition.template;

import java.util.Map;

public record TitleCashPositionTemplateAdjuster(Map<String, Double> factors) implements CashPositionTemplateModifier {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(CashPositionTemplate item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
