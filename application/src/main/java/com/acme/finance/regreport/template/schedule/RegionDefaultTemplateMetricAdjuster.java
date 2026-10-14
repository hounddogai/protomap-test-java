package com.acme.finance.regreport.template.schedule;

import java.util.Map;

public record RegionDefaultTemplateMetricAdjuster(Map<String, Double> factors) implements DefaultTemplateMetricStep {
    @Override
    public String describe() {
        return "by region";
    }

    @Override
    public double adjust(DefaultTemplateMetric item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
