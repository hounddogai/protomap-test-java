package com.acme.finance.cashmgmt.bankstatement.quota;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record DefaultBankStatementDraftCodePrefixRule(String prefix) implements DefaultBankStatementDraftRule {
    @Override
    public List<String> check(DefaultBankStatementDraft item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
