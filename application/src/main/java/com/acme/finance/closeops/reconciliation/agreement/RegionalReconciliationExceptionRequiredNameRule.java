package com.acme.finance.closeops.reconciliation.agreement;

import java.util.ArrayList;
import java.util.List;

public record RegionalReconciliationExceptionRequiredNameRule(
        String message) implements RegionalReconciliationExceptionRule {
    @Override
    public List<String> check(RegionalReconciliationException item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
