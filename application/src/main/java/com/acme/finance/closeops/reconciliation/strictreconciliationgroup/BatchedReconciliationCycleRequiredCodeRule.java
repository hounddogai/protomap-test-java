package com.acme.finance.closeops.reconciliation.strictreconciliationgroup;

import java.util.ArrayList;
import java.util.List;

public record BatchedReconciliationCycleRequiredCodeRule(String message) implements BatchedReconciliationCycleRule {
    @Override
    public List<String> check(BatchedReconciliationCycle item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
