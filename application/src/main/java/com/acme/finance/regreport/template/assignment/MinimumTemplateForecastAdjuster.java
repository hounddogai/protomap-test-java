package com.acme.finance.regreport.template.assignment;

public record MinimumTemplateForecastAdjuster(double minimum) implements TemplateForecastAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(TemplateForecast item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
