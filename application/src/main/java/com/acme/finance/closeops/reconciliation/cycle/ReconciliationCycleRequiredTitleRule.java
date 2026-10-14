package com.acme.finance.closeops.reconciliation.cycle;

import java.util.ArrayList;
import java.util.List;

public record ReconciliationCycleRequiredTitleRule(String message) implements ReconciliationCycleRule {
    @Override
    public List<String> check(ReconciliationCycle item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
