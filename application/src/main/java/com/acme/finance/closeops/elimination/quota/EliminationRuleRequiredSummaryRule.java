package com.acme.finance.closeops.elimination.quota;

import java.util.ArrayList;
import java.util.List;

public record EliminationRuleRequiredSummaryRule(String message) implements EliminationRuleRule {
    @Override
    public List<String> check(EliminationRule item) {
        if ("".equals(item.getSummary().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
