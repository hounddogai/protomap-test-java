package com.acme.finance.cashmgmt.cashposition.agreement;

import java.util.Map;

public record NameScheduledCashPositionAgreementAdjuster(
        Map<String, Double> factors) implements ScheduledCashPositionAgreementFactor {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(ScheduledCashPositionAgreement item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
