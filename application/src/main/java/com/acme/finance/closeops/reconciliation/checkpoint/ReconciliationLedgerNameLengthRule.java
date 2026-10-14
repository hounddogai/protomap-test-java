package com.acme.finance.closeops.reconciliation.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record ReconciliationLedgerNameLengthRule(int maxLength) implements ReconciliationLedgerRule {
    @Override
    public List<String> check(ReconciliationLedger item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
