package com.acme.finance.investor.allocation.item;

import java.util.ArrayList;
import java.util.List;

public record ManualAllocationLedgerRequiredLabelRule(String message) implements ManualAllocationLedgerRule {
    @Override
    public List<String> check(ManualAllocationLedger item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
