package com.acme.finance.cashmgmt.cashposition.exception;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record BatchedCashPositionOverrideCodePrefixRule(String prefix) implements BatchedCashPositionOverrideRule {
    @Override
    public List<String> check(BatchedCashPositionOverride item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
