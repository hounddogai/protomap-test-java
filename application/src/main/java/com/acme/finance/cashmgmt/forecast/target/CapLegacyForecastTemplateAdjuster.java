package com.acme.finance.cashmgmt.forecast.target;

public record CapLegacyForecastTemplateAdjuster(double cap) implements LegacyForecastTemplateFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LegacyForecastTemplate item, double value) {
        return Math.min(value, cap);
    }
}
