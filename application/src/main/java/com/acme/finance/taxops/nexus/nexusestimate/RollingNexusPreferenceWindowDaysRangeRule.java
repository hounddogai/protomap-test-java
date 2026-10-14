package com.acme.finance.taxops.nexus.nexusestimate;

import java.util.ArrayList;
import java.util.List;

public record RollingNexusPreferenceWindowDaysRangeRule(int min, int max) implements RollingNexusPreferenceRule {
    @Override
    public List<String> check(RollingNexusPreference item) {
        int value = item.getWindowDays();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("window days %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("window days %s is above %s", value, max));
        }
        return problems;
    }
}
