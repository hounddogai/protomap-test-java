package com.acme.finance.closeops.reconciliation.threshold;

import java.util.ArrayList;
import java.util.List;

public record ReconciliationSlotRequiredContactEmailRule(String message) implements ReconciliationSlotRule {
    @Override
    public List<String> check(ReconciliationSlot item) {
        if ("".equals(item.getContactEmail().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
