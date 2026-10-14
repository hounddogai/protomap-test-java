package com.acme.finance.regreport.template.assignment;

public record PercentTemplateForecastAdjuster(double percent) implements TemplateForecastAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(TemplateForecast item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
