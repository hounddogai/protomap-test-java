package com.acme.finance.leasing.remeasurement.window;

import java.util.ArrayList;
import java.util.List;

public record CappedRemeasurementScheduleTitleLengthRule(int maxLength) implements CappedRemeasurementScheduleRule {
    @Override
    public List<String> check(CappedRemeasurementSchedule item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
