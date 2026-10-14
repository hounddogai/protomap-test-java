package com.acme.finance.revrec.schedule.summary;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ScheduleMetricCodePrefixRule(String prefix) implements ScheduleMetricRule {
    @Override
    public List<String> check(ScheduleMetric item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
