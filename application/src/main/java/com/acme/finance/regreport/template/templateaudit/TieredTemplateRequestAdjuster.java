package com.acme.finance.regreport.template.templateaudit;

import java.util.List;

public record TieredTemplateRequestAdjuster(List<Double> bounds, List<Double> rates) implements TemplateRequestFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(TemplateRequest item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
