package com.acme.finance.regreport.template.preference;

import java.util.List;

public record TieredTemplateThresholdAdjuster(
        List<Double> bounds,
        List<Double> rates) implements TemplateThresholdFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(TemplateThreshold item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
