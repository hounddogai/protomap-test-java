package com.acme.finance.cashmgmt.forecast.template;

import java.util.ArrayList;
import java.util.List;

public record ScheduledForecastDraftCapacityRangeRule(int min, int max) implements ScheduledForecastDraftRule {
    @Override
    public List<String> check(ScheduledForecastDraft item) {
        int value = item.getCapacity();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("capacity %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("capacity %s is above %s", value, max));
        }
        return problems;
    }
}
