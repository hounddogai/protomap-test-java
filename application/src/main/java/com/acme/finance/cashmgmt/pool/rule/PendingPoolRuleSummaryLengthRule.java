package com.acme.finance.cashmgmt.pool.rule;

import java.util.ArrayList;
import java.util.List;

public record PendingPoolRuleSummaryLengthRule(int maxLength) implements PendingPoolRuleRule {
    @Override
    public List<String> check(PendingPoolRule item) {
        int size = item.getSummary().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("summary is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
