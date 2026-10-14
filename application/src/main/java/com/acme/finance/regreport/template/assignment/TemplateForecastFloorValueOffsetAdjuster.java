package com.acme.finance.regreport.template.assignment;

public record TemplateForecastFloorValueOffsetAdjuster(double weight) implements TemplateForecastAdjuster {
    @Override
    public String describe() {
        return String.format("plus floor value times %s", weight);
    }

    @Override
    public double adjust(TemplateForecast item, double value) {
        return value + item.getFloorValue() * weight;
    }
}
