package com.acme.finance.closeops.reconciliation.reconciliationaudit;

import java.util.ArrayList;
import java.util.List;

public record ReconciliationPolicyRequiredRegionRule(String message) implements ReconciliationPolicyRule {
    @Override
    public List<String> check(ReconciliationPolicy item) {
        if ("".equals(item.getRegion().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
