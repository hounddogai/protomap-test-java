package com.acme.finance.cashmgmt.bankstatement.draft;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record BankStatementDraftCodePrefixRule(String prefix) implements BankStatementDraftRule {
    @Override
    public List<String> check(BankStatementDraft item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
