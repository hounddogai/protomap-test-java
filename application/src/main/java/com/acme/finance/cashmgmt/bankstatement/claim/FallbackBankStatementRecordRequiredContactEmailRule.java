package com.acme.finance.cashmgmt.bankstatement.claim;

import java.util.ArrayList;
import java.util.List;

public record FallbackBankStatementRecordRequiredContactEmailRule(
        String message) implements FallbackBankStatementRecordRule {
    @Override
    public List<String> check(FallbackBankStatementRecord item) {
        if ("".equals(item.getContactEmail().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
