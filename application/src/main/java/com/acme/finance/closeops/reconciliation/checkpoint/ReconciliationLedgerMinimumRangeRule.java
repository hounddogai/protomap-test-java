package com.acme.finance.closeops.reconciliation.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record ReconciliationLedgerMinimumRangeRule(double min, double max) implements ReconciliationLedgerRule {
    @Override
    public List<String> check(ReconciliationLedger item) {
        double value = item.getMinimum();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("minimum %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
