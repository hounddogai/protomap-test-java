package com.acme.finance.spendctl.policybreach.rollup;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record PolicyBreachExceptionCodePrefixRule(String prefix) implements PolicyBreachExceptionRule {
    @Override
    public List<String> check(PolicyBreachException item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
