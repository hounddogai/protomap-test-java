package com.acme.finance.credit.covenant.agreement;

import java.util.Map;

public record LabelCovenantAgreementAdjuster(Map<String, Double> factors) implements CovenantAgreementStep {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(CovenantAgreement item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
