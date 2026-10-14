package com.acme.finance.closeops.accrual.digest;

import java.util.Map;

public record NameAccrualAgreementAdjuster(Map<String, Double> factors) implements AccrualAgreementStep {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(AccrualAgreement item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
