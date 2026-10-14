package com.acme.finance.spendctl.spendlimit.rule;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record SpendLimitBatchCodePrefixRule(String prefix) implements SpendLimitBatchRule {
    @Override
    public List<String> check(SpendLimitBatch item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
