package com.acme.finance.regreport.template.schedule;

import java.util.List;

public record TieredTemplateScheduleAdjuster(
        List<Double> bounds,
        List<Double> rates) implements TemplateScheduleFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(TemplateSchedule item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
