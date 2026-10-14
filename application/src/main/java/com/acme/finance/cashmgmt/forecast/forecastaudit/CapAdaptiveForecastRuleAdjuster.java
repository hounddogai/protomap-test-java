package com.acme.finance.cashmgmt.forecast.forecastaudit;

public record CapAdaptiveForecastRuleAdjuster(double cap) implements AdaptiveForecastRuleStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(AdaptiveForecastRule item, double value) {
        return Math.min(value, cap);
    }
}
