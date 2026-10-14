package com.acme.finance.closeops.reconciliation.cycle;

import java.util.ArrayList;
import java.util.List;

public record ReconciliationCycleRequiredInvoiceRefRule(String message) implements ReconciliationCycleRule {
    @Override
    public List<String> check(ReconciliationCycle item) {
        if ("".equals(item.getInvoiceRef().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
