package com.acme.finance.closeops.elimination.ledger;

import java.util.ArrayList;
import java.util.List;

public record EliminationLedgerRequiredPhoneRule(String message) implements EliminationLedgerRule {
    @Override
    public List<String> check(EliminationLedger item) {
        if ("".equals(item.getPhone().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
