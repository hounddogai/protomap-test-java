package com.acme.finance.cashmgmt.forecast.forecastaudit;

public record MinimumAdaptiveForecastRuleAdjuster(double minimum) implements AdaptiveForecastRuleStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(AdaptiveForecastRule item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
