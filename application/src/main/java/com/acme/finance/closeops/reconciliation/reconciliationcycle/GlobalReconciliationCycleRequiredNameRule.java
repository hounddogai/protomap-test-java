package com.acme.finance.closeops.reconciliation.reconciliationcycle;

import java.util.ArrayList;
import java.util.List;

public record GlobalReconciliationCycleRequiredNameRule(String message) implements GlobalReconciliationCycleRule {
    @Override
    public List<String> check(GlobalReconciliationCycle item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
