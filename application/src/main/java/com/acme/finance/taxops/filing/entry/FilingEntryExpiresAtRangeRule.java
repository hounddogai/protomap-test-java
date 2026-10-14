package com.acme.finance.taxops.filing.entry;

import java.util.ArrayList;
import java.util.List;

public record FilingEntryExpiresAtRangeRule(int min, int max) implements FilingEntryRule {
    @Override
    public List<String> check(FilingEntry item) {
        int value = item.getExpiresAt();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("expires at %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("expires at %s is above %s", value, max));
        }
        return problems;
    }
}
