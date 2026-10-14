package com.acme.finance.regreport.template.profile;

import java.util.List;

public record TieredTemplateProfileAdjuster(List<Double> bounds, List<Double> rates) implements TemplateProfileStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(TemplateProfile item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
