package com.acme.finance.fpna.allocation.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record DefaultAllocationLedgerRequiredCodeRule(String message) implements DefaultAllocationLedgerRule {
    @Override
    public List<String> check(DefaultAllocationLedger item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
