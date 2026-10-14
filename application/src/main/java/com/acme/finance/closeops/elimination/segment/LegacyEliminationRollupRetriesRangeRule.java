package com.acme.finance.closeops.elimination.segment;

import java.util.ArrayList;
import java.util.List;

public record LegacyEliminationRollupRetriesRangeRule(int min, int max) implements LegacyEliminationRollupRule {
    @Override
    public List<String> check(LegacyEliminationRollup item) {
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
