package com.acme.finance.cashmgmt.forecast.agreement;

import java.util.Map;

public record LocalePrimaryForecastAgreementAdjuster(
        Map<String, Double> factors) implements PrimaryForecastAgreementStep {
    @Override
    public String describe() {
        return "by locale";
    }

    @Override
    public double adjust(PrimaryForecastAgreement item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
