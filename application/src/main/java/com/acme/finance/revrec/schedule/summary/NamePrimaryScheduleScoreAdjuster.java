package com.acme.finance.revrec.schedule.summary;

import java.util.Map;

public record NamePrimaryScheduleScoreAdjuster(Map<String, Double> factors) implements PrimaryScheduleScoreModifier {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(PrimaryScheduleScore item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
