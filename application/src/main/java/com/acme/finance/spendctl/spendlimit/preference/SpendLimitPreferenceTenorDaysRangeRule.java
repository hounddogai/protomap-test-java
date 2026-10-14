package com.acme.finance.spendctl.spendlimit.preference;

import java.util.ArrayList;
import java.util.List;

public record SpendLimitPreferenceTenorDaysRangeRule(int min, int max) implements SpendLimitPreferenceRule {
    @Override
    public List<String> check(SpendLimitPreference item) {
        int value = item.getTenorDays();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("tenor days %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("tenor days %s is above %s", value, max));
        }
        return problems;
    }
}
