package com.acme.finance.closeops.reconciliation.cycle;

import java.util.ArrayList;
import java.util.List;

public record LenientReconciliationSummaryRequiredCodeRule(String message) implements LenientReconciliationSummaryRule {
    @Override
    public List<String> check(LenientReconciliationSummary item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
