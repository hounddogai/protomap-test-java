package com.acme.finance.regreport.validation.template;

import java.util.List;

public record TieredValidationTemplateAdjuster(
        List<Double> bounds,
        List<Double> rates) implements ValidationTemplateFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(ValidationTemplate item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
