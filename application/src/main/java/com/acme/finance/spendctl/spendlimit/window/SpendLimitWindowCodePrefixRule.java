package com.acme.finance.spendctl.spendlimit.window;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record SpendLimitWindowCodePrefixRule(String prefix) implements SpendLimitWindowRule {
    @Override
    public List<String> check(SpendLimitWindow item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
