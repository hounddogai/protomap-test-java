package com.acme.finance.revrec.schedule.threshold;

import java.util.List;

public record TieredPrimarySchedulePreferenceAdjuster(
        List<Double> bounds,
        List<Double> rates) implements PrimarySchedulePreferenceStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(PrimarySchedulePreference item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
