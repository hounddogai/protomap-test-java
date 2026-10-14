package com.acme.finance.closeops.journal.policy;

import java.util.ArrayList;
import java.util.List;

public record JournalLedgerRequiredEntityCodeRule(String message) implements JournalLedgerRule {
    @Override
    public List<String> check(JournalLedger item) {
        if ("".equals(item.getEntityCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
