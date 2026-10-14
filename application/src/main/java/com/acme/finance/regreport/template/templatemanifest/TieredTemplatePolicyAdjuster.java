package com.acme.finance.regreport.template.templatemanifest;

import java.util.List;

public record TieredTemplatePolicyAdjuster(List<Double> bounds, List<Double> rates) implements TemplatePolicyAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(TemplatePolicy item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
