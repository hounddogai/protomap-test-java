package com.acme.finance.closeops.reconciliation.rollup;

import java.util.ArrayList;
import java.util.List;

public record ReconciliationRollupAttemptsRangeRule(int min, int max) implements ReconciliationRollupRule {
    @Override
    public List<String> check(ReconciliationRollup item) {
        int value = item.getAttempts();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("attempts %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
