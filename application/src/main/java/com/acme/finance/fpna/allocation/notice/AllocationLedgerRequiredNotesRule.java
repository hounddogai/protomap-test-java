package com.acme.finance.fpna.allocation.notice;

import java.util.ArrayList;
import java.util.List;

public record AllocationLedgerRequiredNotesRule(String message) implements AllocationLedgerRule {
    @Override
    public List<String> check(AllocationLedger item) {
        if ("".equals(item.getNotes().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
