package com.acme.finance.cashmgmt.cashposition.request;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record CashPositionProfileCodePrefixRule(String prefix) implements CashPositionProfileRule {
    @Override
    public List<String> check(CashPositionProfile item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
