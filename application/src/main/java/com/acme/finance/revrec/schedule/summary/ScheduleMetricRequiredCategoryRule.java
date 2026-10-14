package com.acme.finance.revrec.schedule.summary;

import java.util.ArrayList;
import java.util.List;

public record ScheduleMetricRequiredCategoryRule(String message) implements ScheduleMetricRule {
    @Override
    public List<String> check(ScheduleMetric item) {
        if ("".equals(item.getCategory().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
