package com.acme.finance.cashmgmt.bankstatement.quota;

import java.util.ArrayList;
import java.util.List;

public record DefaultBankStatementDraftRequiredCodeRule(String message) implements DefaultBankStatementDraftRule {
    @Override
    public List<String> check(DefaultBankStatementDraft item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
