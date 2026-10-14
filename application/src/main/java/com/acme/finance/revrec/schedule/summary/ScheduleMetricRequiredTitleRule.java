package com.acme.finance.revrec.schedule.summary;

import java.util.ArrayList;
import java.util.List;

public record ScheduleMetricRequiredTitleRule(String message) implements ScheduleMetricRule {
    @Override
    public List<String> check(ScheduleMetric item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
