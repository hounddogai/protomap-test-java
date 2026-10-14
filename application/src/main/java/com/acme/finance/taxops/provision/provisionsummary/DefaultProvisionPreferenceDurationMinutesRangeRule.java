package com.acme.finance.taxops.provision.provisionsummary;

import java.util.ArrayList;
import java.util.List;

public record DefaultProvisionPreferenceDurationMinutesRangeRule(
        int min,
        int max) implements DefaultProvisionPreferenceRule {
    @Override
    public List<String> check(DefaultProvisionPreference item) {
        int value = item.getDurationMinutes();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("duration minutes %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("duration minutes %s is above %s", value, max));
        }
        return problems;
    }
}
