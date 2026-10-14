package com.acme.finance.leasing.lease.milestone;

import java.util.ArrayList;
import java.util.List;

public record LeaseLedgerRequiredUnitRule(String message) implements LeaseLedgerRule {
    @Override
    public List<String> check(LeaseLedger item) {
        if ("".equals(item.getUnit().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
