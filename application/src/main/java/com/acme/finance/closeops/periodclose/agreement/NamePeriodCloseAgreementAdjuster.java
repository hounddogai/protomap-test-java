package com.acme.finance.closeops.periodclose.agreement;

import java.util.Map;

public record NamePeriodCloseAgreementAdjuster(Map<String, Double> factors) implements PeriodCloseAgreementStep {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(PeriodCloseAgreement item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
