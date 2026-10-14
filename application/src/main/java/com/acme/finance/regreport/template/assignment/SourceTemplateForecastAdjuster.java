package com.acme.finance.regreport.template.assignment;

import java.util.Map;

public record SourceTemplateForecastAdjuster(Map<String, Double> factors) implements TemplateForecastAdjuster {
    @Override
    public String describe() {
        return "by source";
    }

    @Override
    public double adjust(TemplateForecast item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
