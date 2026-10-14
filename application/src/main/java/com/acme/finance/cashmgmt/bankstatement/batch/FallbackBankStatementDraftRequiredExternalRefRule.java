package com.acme.finance.cashmgmt.bankstatement.batch;

import java.util.ArrayList;
import java.util.List;

public record FallbackBankStatementDraftRequiredExternalRefRule(
        String message) implements FallbackBankStatementDraftRule {
    @Override
    public List<String> check(FallbackBankStatementDraft item) {
        if ("".equals(item.getExternalRef().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
