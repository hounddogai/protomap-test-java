package com.acme.finance.cashmgmt.forecast.adjustment;

import java.util.Map;

public record LabelForecastAgreementAdjuster(Map<String, Double> factors) implements ForecastAgreementAdjuster {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(ForecastAgreement item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
