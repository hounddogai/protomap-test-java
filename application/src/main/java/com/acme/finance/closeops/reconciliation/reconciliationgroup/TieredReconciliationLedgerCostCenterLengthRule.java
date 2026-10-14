package com.acme.finance.closeops.reconciliation.reconciliationgroup;

import java.util.ArrayList;
import java.util.List;

public record TieredReconciliationLedgerCostCenterLengthRule(int maxLength) implements TieredReconciliationLedgerRule {
    @Override
    public List<String> check(TieredReconciliationLedger item) {
        int size = item.getCostCenter().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("cost center is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
