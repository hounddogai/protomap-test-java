package com.acme.finance.revrec.schedule.threshold;

import java.util.Map;

public record CountryPrimarySchedulePreferenceAdjuster(
        Map<String, Double> factors) implements PrimarySchedulePreferenceStep {
    @Override
    public String describe() {
        return "by country";
    }

    @Override
    public double adjust(PrimarySchedulePreference item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
