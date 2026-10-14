package com.acme.finance.cashmgmt.cashposition.rule;

import java.util.ArrayList;
import java.util.List;

public record CashPositionRuleRequiredLabelRule(String message) implements CashPositionRuleRule {
    @Override
    public List<String> check(CashPositionRule item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
