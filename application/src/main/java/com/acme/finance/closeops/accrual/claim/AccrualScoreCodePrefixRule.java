package com.acme.finance.closeops.accrual.claim;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record AccrualScoreCodePrefixRule(String prefix) implements AccrualScoreRule {
    @Override
    public List<String> check(AccrualScore item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
