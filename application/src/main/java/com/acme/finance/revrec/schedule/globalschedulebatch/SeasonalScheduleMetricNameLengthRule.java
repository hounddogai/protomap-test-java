package com.acme.finance.revrec.schedule.globalschedulebatch;

import java.util.ArrayList;
import java.util.List;

public record SeasonalScheduleMetricNameLengthRule(int maxLength) implements SeasonalScheduleMetricRule {
    @Override
    public List<String> check(SeasonalScheduleMetric item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
