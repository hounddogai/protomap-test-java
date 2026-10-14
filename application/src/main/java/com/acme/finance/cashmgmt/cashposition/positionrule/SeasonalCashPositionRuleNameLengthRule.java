package com.acme.finance.cashmgmt.cashposition.positionrule;

import java.util.ArrayList;
import java.util.List;

public record SeasonalCashPositionRuleNameLengthRule(int maxLength) implements SeasonalCashPositionRuleRule {
    @Override
    public List<String> check(SeasonalCashPositionRule item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
