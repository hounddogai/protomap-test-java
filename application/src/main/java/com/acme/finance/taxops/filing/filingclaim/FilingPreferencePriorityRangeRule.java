package com.acme.finance.taxops.filing.filingclaim;

import java.util.ArrayList;
import java.util.List;

public record FilingPreferencePriorityRangeRule(int min, int max) implements FilingPreferenceRule {
    @Override
    public List<String> check(FilingPreference item) {
        int value = item.getPriority();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("priority %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("priority %s is above %s", value, max));
        }
        return problems;
    }
}
