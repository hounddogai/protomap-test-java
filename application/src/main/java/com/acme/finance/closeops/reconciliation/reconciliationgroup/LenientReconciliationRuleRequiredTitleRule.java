package com.acme.finance.closeops.reconciliation.reconciliationgroup;

import java.util.ArrayList;
import java.util.List;

public record LenientReconciliationRuleRequiredTitleRule(String message) implements LenientReconciliationRuleRule {
    @Override
    public List<String> check(LenientReconciliationRule item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
