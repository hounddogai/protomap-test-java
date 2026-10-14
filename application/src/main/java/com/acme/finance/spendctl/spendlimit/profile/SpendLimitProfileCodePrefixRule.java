package com.acme.finance.spendctl.spendlimit.profile;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record SpendLimitProfileCodePrefixRule(String prefix) implements SpendLimitProfileRule {
    @Override
    public List<String> check(SpendLimitProfile item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
