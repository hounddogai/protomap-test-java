package com.acme.finance.closeops.reconciliation.reconciliationaudit;

import java.util.ArrayList;
import java.util.List;

public record ReconciliationPolicyRegionLengthRule(int maxLength) implements ReconciliationPolicyRule {
    @Override
    public List<String> check(ReconciliationPolicy item) {
        int size = item.getRegion().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("region is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
