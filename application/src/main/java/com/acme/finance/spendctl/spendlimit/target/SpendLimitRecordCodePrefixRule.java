package com.acme.finance.spendctl.spendlimit.target;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record SpendLimitRecordCodePrefixRule(String prefix) implements SpendLimitRecordRule {
    @Override
    public List<String> check(SpendLimitRecord item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
