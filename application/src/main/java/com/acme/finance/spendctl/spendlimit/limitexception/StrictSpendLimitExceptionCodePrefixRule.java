package com.acme.finance.spendctl.spendlimit.limitexception;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record StrictSpendLimitExceptionCodePrefixRule(String prefix) implements StrictSpendLimitExceptionRule {
    @Override
    public List<String> check(StrictSpendLimitException item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
