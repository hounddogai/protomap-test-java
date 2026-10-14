package com.acme.finance.cashmgmt.pool.rule;

import java.util.ArrayList;
import java.util.List;

public record PendingPoolRuleRequiredNameRule(String message) implements PendingPoolRuleRule {
    @Override
    public List<String> check(PendingPoolRule item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
