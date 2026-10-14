package com.acme.finance.closeops.reconciliation.reconciliationgroup;

import java.util.ArrayList;
import java.util.List;

public record TieredReconciliationLedgerRequiredCostCenterRule(
        String message) implements TieredReconciliationLedgerRule {
    @Override
    public List<String> check(TieredReconciliationLedger item) {
        if ("".equals(item.getCostCenter().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
