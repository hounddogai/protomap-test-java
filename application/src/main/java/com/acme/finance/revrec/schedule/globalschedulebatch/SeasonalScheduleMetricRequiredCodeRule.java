package com.acme.finance.revrec.schedule.globalschedulebatch;

import java.util.ArrayList;
import java.util.List;

public record SeasonalScheduleMetricRequiredCodeRule(String message) implements SeasonalScheduleMetricRule {
    @Override
    public List<String> check(SeasonalScheduleMetric item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
