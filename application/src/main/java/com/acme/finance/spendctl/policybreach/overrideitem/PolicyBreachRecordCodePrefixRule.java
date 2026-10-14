package com.acme.finance.spendctl.policybreach.overrideitem;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record PolicyBreachRecordCodePrefixRule(String prefix) implements PolicyBreachRecordRule {
    @Override
    public List<String> check(PolicyBreachRecord item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
