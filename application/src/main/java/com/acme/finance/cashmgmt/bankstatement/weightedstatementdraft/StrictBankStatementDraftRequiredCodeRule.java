package com.acme.finance.cashmgmt.bankstatement.weightedstatementdraft;

import java.util.ArrayList;
import java.util.List;

public record StrictBankStatementDraftRequiredCodeRule(String message) implements StrictBankStatementDraftRule {
    @Override
    public List<String> check(StrictBankStatementDraft item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
