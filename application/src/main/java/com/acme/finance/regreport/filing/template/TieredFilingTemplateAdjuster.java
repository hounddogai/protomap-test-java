package com.acme.finance.regreport.filing.template;

import java.util.List;

public record TieredFilingTemplateAdjuster(List<Double> bounds, List<Double> rates) implements FilingTemplateFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(FilingTemplate item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
