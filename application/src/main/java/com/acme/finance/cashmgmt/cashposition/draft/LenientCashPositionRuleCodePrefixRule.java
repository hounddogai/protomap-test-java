package com.acme.finance.cashmgmt.cashposition.draft;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record LenientCashPositionRuleCodePrefixRule(String prefix) implements LenientCashPositionRuleRule {
    @Override
    public List<String> check(LenientCashPositionRule item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
