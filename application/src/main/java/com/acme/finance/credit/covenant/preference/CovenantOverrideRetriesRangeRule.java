package com.acme.finance.credit.covenant.preference;

import java.util.ArrayList;
import java.util.List;

public record CovenantOverrideRetriesRangeRule(int min, int max) implements CovenantOverrideRule {
    @Override
    public List<String> check(CovenantOverride item) {
        int value = item.getRetries();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("retries %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("retries %s is above %s", value, max));
        }
        return problems;
    }
}
