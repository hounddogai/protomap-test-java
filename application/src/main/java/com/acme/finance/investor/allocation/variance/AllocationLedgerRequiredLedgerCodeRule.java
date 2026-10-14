package com.acme.finance.investor.allocation.variance;

import java.util.ArrayList;
import java.util.List;

public record AllocationLedgerRequiredLedgerCodeRule(String message) implements AllocationLedgerRule {
    @Override
    public List<String> check(AllocationLedger item) {
        if ("".equals(item.getLedgerCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
