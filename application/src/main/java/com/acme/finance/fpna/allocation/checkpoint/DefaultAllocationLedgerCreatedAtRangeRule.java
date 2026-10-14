package com.acme.finance.fpna.allocation.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record DefaultAllocationLedgerCreatedAtRangeRule(int min, int max) implements DefaultAllocationLedgerRule {
    @Override
    public List<String> check(DefaultAllocationLedger item) {
        int value = item.getCreatedAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("created at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
