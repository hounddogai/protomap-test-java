package com.acme.finance.closeops.reconciliation.reconciliationaudit;

import java.util.ArrayList;
import java.util.List;

public record ReconciliationPolicyRequiredCodeRule(String message) implements ReconciliationPolicyRule {
    @Override
    public List<String> check(ReconciliationPolicy item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
