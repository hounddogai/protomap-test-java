package com.acme.finance.closeops.elimination.ledger;

import java.util.ArrayList;
import java.util.List;

public record EliminationLedgerRequiredTitleRule(String message) implements EliminationLedgerRule {
    @Override
    public List<String> check(EliminationLedger item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
