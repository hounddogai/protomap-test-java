package com.acme.finance.investor.allocation.variance;

import java.util.ArrayList;
import java.util.List;

public record AllocationLedgerRequiredCodeRule(String message) implements AllocationLedgerRule {
    @Override
    public List<String> check(AllocationLedger item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
