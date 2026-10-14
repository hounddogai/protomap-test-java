package com.acme.finance.regreport.template.plan;

import java.util.List;

public record TieredTemplateRecordAdjuster(List<Double> bounds, List<Double> rates) implements TemplateRecordModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(TemplateRecord item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
