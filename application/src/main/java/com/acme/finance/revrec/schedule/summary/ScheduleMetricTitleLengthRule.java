package com.acme.finance.revrec.schedule.summary;

import java.util.ArrayList;
import java.util.List;

public record ScheduleMetricTitleLengthRule(int maxLength) implements ScheduleMetricRule {
    @Override
    public List<String> check(ScheduleMetric item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
