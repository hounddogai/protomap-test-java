package com.acme.finance.closeops.elimination.rule;

import java.util.ArrayList;
import java.util.List;

public record SeasonalEliminationRuleRequiredTitleRule(String message) implements SeasonalEliminationRuleRule {
    @Override
    public List<String> check(SeasonalEliminationRule item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
