package com.acme.finance.cashmgmt.cashposition.template;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record CashPositionEntryCodePrefixRule(String prefix) implements CashPositionEntryRule {
    @Override
    public List<String> check(CashPositionEntry item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
