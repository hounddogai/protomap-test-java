package com.acme.finance.regreport.template.schedule;

import java.util.List;

public record TieredCappedTemplateMetricAdjuster(
        List<Double> bounds,
        List<Double> rates) implements CappedTemplateMetricFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(CappedTemplateMetric item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
