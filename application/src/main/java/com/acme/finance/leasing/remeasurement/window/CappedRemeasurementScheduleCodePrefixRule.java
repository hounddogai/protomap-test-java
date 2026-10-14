package com.acme.finance.leasing.remeasurement.window;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record CappedRemeasurementScheduleCodePrefixRule(String prefix) implements CappedRemeasurementScheduleRule {
    @Override
    public List<String> check(CappedRemeasurementSchedule item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
