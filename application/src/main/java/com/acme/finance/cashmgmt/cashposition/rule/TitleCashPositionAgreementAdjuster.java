package com.acme.finance.cashmgmt.cashposition.rule;

import java.util.Map;

public record TitleCashPositionAgreementAdjuster(Map<String, Double> factors) implements CashPositionAgreementModifier {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(CashPositionAgreement item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
