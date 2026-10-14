package com.acme.finance.closeops.reconciliation.cycle;

import java.util.ArrayList;
import java.util.List;

public record ReconciliationCycleInvoiceRefLengthRule(int maxLength) implements ReconciliationCycleRule {
    @Override
    public List<String> check(ReconciliationCycle item) {
        int size = item.getInvoiceRef().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("invoice ref is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
