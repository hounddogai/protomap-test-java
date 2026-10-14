package com.acme.finance.closeops.accrual.preference;

import java.util.ArrayList;
import java.util.List;

public record LegacyAccrualPreferenceAttemptsRangeRule(int min, int max) implements LegacyAccrualPreferenceRule {
    @Override
    public List<String> check(LegacyAccrualPreference item) {
        int value = item.getAttempts();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("attempts %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("attempts %s is above %s", value, max));
        }
        return problems;
    }
}
