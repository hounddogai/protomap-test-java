package com.acme.finance.cashmgmt.cashposition.rule;

import java.util.ArrayList;
import java.util.List;

public record CashPositionRuleRequiredExternalRefRule(String message) implements CashPositionRuleRule {
    @Override
    public List<String> check(CashPositionRule item) {
        if ("".equals(item.getExternalRef().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
