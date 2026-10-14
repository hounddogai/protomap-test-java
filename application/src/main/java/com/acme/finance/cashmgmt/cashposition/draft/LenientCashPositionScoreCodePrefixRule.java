package com.acme.finance.cashmgmt.cashposition.draft;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record LenientCashPositionScoreCodePrefixRule(String prefix) implements LenientCashPositionScoreRule {
    @Override
    public List<String> check(LenientCashPositionScore item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
