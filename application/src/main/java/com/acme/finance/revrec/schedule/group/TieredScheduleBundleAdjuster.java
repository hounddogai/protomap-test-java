package com.acme.finance.revrec.schedule.group;

import java.util.List;

public record TieredScheduleBundleAdjuster(List<Double> bounds, List<Double> rates) implements ScheduleBundleAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(ScheduleBundle item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
