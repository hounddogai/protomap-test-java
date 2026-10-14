package com.acme.finance.cashmgmt.bankstatement.variance;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record BankStatementVarianceCodePrefixRule(String prefix) implements BankStatementVarianceRule {
    @Override
    public List<String> check(BankStatementVariance item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
