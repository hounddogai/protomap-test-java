package com.acme.finance.credit.creditline.budget;

import java.util.Map;

public record CategoryCreditLineAgreementAdjuster(Map<String, Double> factors) implements CreditLineAgreementAdjuster {
    @Override
    public String describe() {
        return "by category";
    }

    @Override
    public double adjust(CreditLineAgreement item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
