package com.acme.finance.cashmgmt.bankstatement.draft;

import java.util.ArrayList;
import java.util.List;

public record BankStatementDraftRequiredLocaleRule(String message) implements BankStatementDraftRule {
    @Override
    public List<String> check(BankStatementDraft item) {
        if ("".equals(item.getLocale().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
