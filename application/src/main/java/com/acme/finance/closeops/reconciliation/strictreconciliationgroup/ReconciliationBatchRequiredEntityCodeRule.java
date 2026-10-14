package com.acme.finance.closeops.reconciliation.strictreconciliationgroup;

import java.util.ArrayList;
import java.util.List;

public record ReconciliationBatchRequiredEntityCodeRule(String message) implements ReconciliationBatchRule {
    @Override
    public List<String> check(ReconciliationBatch item) {
        if ("".equals(item.getEntityCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
