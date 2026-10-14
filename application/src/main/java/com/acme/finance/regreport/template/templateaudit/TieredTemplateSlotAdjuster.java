package com.acme.finance.regreport.template.templateaudit;

import java.util.List;

public record TieredTemplateSlotAdjuster(List<Double> bounds, List<Double> rates) implements TemplateSlotStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(TemplateSlot item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
