package com.acme.finance.spendctl.spendlimit.milestone;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record GlobalSpendLimitRecordCodePrefixRule(String prefix) implements GlobalSpendLimitRecordRule {
    @Override
    public List<String> check(GlobalSpendLimitRecord item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
