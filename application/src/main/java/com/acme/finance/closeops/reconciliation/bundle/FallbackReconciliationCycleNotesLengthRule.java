package com.acme.finance.closeops.reconciliation.bundle;

import java.util.ArrayList;
import java.util.List;

public record FallbackReconciliationCycleNotesLengthRule(int maxLength) implements FallbackReconciliationCycleRule {
    @Override
    public List<String> check(FallbackReconciliationCycle item) {
        int size = item.getNotes().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("notes is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
