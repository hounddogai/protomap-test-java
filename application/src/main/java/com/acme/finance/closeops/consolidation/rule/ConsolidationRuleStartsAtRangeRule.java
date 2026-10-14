package com.acme.finance.closeops.consolidation.rule;

import java.util.ArrayList;
import java.util.List;

public record ConsolidationRuleStartsAtRangeRule(int min, int max) implements ConsolidationRuleRule {
    @Override
    public List<String> check(ConsolidationRule item) {
        int value = item.getStartsAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("starts at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
