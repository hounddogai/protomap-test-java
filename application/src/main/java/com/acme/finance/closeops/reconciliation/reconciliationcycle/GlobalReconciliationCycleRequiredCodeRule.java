package com.acme.finance.closeops.reconciliation.reconciliationcycle;

import java.util.ArrayList;
import java.util.List;

public record GlobalReconciliationCycleRequiredCodeRule(String message) implements GlobalReconciliationCycleRule {
    @Override
    public List<String> check(GlobalReconciliationCycle item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
