package com.acme.finance.leasing.remeasurement.rollup;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record RemeasurementScheduleCodePrefixRule(String prefix) implements RemeasurementScheduleRule {
    @Override
    public List<String> check(RemeasurementSchedule item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
