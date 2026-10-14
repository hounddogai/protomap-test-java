package com.acme.finance.revrec.schedule.globalschedulebatch;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record SeasonalScheduleMetricCodePrefixRule(String prefix) implements SeasonalScheduleMetricRule {
    @Override
    public List<String> check(SeasonalScheduleMetric item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
