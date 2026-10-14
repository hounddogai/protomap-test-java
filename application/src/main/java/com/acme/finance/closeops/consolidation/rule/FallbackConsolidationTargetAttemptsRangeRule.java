package com.acme.finance.closeops.consolidation.rule;

import java.util.ArrayList;
import java.util.List;

public record FallbackConsolidationTargetAttemptsRangeRule(
        int min,
        int max) implements FallbackConsolidationTargetRule {
    @Override
    public List<String> check(FallbackConsolidationTarget item) {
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
