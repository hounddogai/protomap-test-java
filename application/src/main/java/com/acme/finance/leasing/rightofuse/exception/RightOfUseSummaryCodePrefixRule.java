package com.acme.finance.leasing.rightofuse.exception;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record RightOfUseSummaryCodePrefixRule(String prefix) implements RightOfUseSummaryRule {
    @Override
    public List<String> check(RightOfUseSummary item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
