package com.acme.finance.credit.creditline.profile;

import java.util.Map;

public record LocaleFallbackCreditLineProfileAdjuster(
        Map<String, Double> factors) implements FallbackCreditLineProfileAdjuster {
    @Override
    public String describe() {
        return "by locale";
    }

    @Override
    public double adjust(FallbackCreditLineProfile item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
