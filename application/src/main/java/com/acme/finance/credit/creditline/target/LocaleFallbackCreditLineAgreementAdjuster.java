package com.acme.finance.credit.creditline.target;

import java.util.Map;

public record LocaleFallbackCreditLineAgreementAdjuster(
        Map<String, Double> factors) implements FallbackCreditLineAgreementAdjuster {
    @Override
    public String describe() {
        return "by locale";
    }

    @Override
    public double adjust(FallbackCreditLineAgreement item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
