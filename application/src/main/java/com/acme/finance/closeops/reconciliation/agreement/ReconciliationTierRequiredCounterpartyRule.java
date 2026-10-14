package com.acme.finance.closeops.reconciliation.agreement;

import java.util.ArrayList;
import java.util.List;

public record ReconciliationTierRequiredCounterpartyRule(String message) implements ReconciliationTierRule {
    @Override
    public List<String> check(ReconciliationTier item) {
        if ("".equals(item.getCounterparty().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
