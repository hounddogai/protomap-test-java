package com.acme.finance.closeops.consolidation.consolidationrule;

import java.util.ArrayList;
import java.util.List;

public record StrictConsolidationRuleAttemptsRangeRule(int min, int max) implements StrictConsolidationRuleRule {
    @Override
    public List<String> check(StrictConsolidationRule item) {
        int value = item.getAttempts();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("attempts %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
