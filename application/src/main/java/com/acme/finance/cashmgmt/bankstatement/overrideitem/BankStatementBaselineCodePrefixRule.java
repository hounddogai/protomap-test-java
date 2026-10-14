package com.acme.finance.cashmgmt.bankstatement.overrideitem;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record BankStatementBaselineCodePrefixRule(String prefix) implements BankStatementBaselineRule {
    @Override
    public List<String> check(BankStatementBaseline item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
