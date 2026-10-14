package com.acme.finance.closeops.reconciliation.threshold;

import java.util.ArrayList;
import java.util.List;

public record ReconciliationSlotRequiredTitleRule(String message) implements ReconciliationSlotRule {
    @Override
    public List<String> check(ReconciliationSlot item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
