package com.acme.finance.cashmgmt.cashposition.rule;

import java.util.ArrayList;
import java.util.List;

public record CashPositionRuleLabelLengthRule(int maxLength) implements CashPositionRuleRule {
    @Override
    public List<String> check(CashPositionRule item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
