package com.acme.finance.cashmgmt.cashposition.positionrule;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record SeasonalCashPositionRuleCodePrefixRule(String prefix) implements SeasonalCashPositionRuleRule {
    @Override
    public List<String> check(SeasonalCashPositionRule item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
