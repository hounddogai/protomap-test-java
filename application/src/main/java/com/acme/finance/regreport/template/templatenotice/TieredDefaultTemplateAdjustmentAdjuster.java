package com.acme.finance.regreport.template.templatenotice;

import java.util.List;

public record TieredDefaultTemplateAdjustmentAdjuster(
        List<Double> bounds,
        List<Double> rates) implements DefaultTemplateAdjustmentAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(DefaultTemplateAdjustment item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
