package com.acme.finance.investor.allocation.proposal;

import java.util.ArrayList;
import java.util.List;

public record AllocationCheckpointRequiredLedgerCodeRule(String message) implements AllocationCheckpointRule {
    @Override
    public List<String> check(AllocationCheckpoint item) {
        if ("".equals(item.getLedgerCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
