package com.acme.finance.closeops.reconciliation.reservation;

import java.util.ArrayList;
import java.util.List;

public record ReconciliationAllocationAttemptsRangeRule(int min, int max) implements ReconciliationAllocationRule {
    @Override
    public List<String> check(ReconciliationAllocation item) {
        int value = item.getAttempts();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("attempts %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
