package com.acme.finance.cashmgmt.bankstatement.milestone;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record AdaptiveBankStatementRecordCodePrefixRule(String prefix) implements AdaptiveBankStatementRecordRule {
    @Override
    public List<String> check(AdaptiveBankStatementRecord item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
