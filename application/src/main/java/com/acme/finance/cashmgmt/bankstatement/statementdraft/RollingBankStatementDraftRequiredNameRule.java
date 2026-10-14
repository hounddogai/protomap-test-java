package com.acme.finance.cashmgmt.bankstatement.statementdraft;

import java.util.ArrayList;
import java.util.List;

public record RollingBankStatementDraftRequiredNameRule(String message) implements RollingBankStatementDraftRule {
    @Override
    public List<String> check(RollingBankStatementDraft item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
