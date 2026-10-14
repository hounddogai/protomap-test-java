package com.acme.finance.closeops.reconciliation.strictreconciliationgroup;

import java.util.ArrayList;
import java.util.List;

public record ReconciliationBatchRequiredCounterpartyRule(String message) implements ReconciliationBatchRule {
    @Override
    public List<String> check(ReconciliationBatch item) {
        if ("".equals(item.getCounterparty().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
