package com.acme.finance.closeops.reconciliation.threshold;

import java.util.ArrayList;
import java.util.List;

public record ReconciliationSlotContactEmailLengthRule(int maxLength) implements ReconciliationSlotRule {
    @Override
    public List<String> check(ReconciliationSlot item) {
        int size = item.getContactEmail().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("contact email is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
