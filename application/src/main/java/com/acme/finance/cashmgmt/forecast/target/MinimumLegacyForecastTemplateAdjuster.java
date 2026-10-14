package com.acme.finance.cashmgmt.forecast.target;

public record MinimumLegacyForecastTemplateAdjuster(double minimum) implements LegacyForecastTemplateFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(LegacyForecastTemplate item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
