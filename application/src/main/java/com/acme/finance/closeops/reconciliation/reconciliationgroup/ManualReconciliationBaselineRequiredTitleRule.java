package com.acme.finance.closeops.reconciliation.reconciliationgroup;

import java.util.ArrayList;
import java.util.List;

public record ManualReconciliationBaselineRequiredTitleRule(
        String message) implements ManualReconciliationBaselineRule {
    @Override
    public List<String> check(ManualReconciliationBaseline item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
