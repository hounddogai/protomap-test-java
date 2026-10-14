package com.acme.finance.fpna.allocation.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record DefaultAllocationLedgerRequiredOwnerIdRule(String message) implements DefaultAllocationLedgerRule {
    @Override
    public List<String> check(DefaultAllocationLedger item) {
        if ("".equals(item.getOwnerId().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
