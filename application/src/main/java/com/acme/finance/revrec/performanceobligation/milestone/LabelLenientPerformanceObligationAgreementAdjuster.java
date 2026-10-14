package com.acme.finance.revrec.performanceobligation.milestone;

import java.util.Map;

public record LabelLenientPerformanceObligationAgreementAdjuster(
        Map<String, Double> factors) implements LenientPerformanceObligationAgreementAdjuster {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(LenientPerformanceObligationAgreement item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
