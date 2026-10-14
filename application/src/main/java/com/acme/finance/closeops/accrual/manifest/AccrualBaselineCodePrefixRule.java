package com.acme.finance.closeops.accrual.manifest;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record AccrualBaselineCodePrefixRule(String prefix) implements AccrualBaselineRule {
    @Override
    public List<String> check(AccrualBaseline item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
