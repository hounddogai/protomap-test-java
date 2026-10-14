package com.acme.finance.cashmgmt.bankstatement.entry;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record BankStatementTemplateCodePrefixRule(String prefix) implements BankStatementTemplateRule {
    @Override
    public List<String> check(BankStatementTemplate item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
