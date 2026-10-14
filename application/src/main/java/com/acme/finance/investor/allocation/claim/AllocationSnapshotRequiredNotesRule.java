package com.acme.finance.investor.allocation.claim;

import java.util.ArrayList;
import java.util.List;

public record AllocationSnapshotRequiredNotesRule(String message) implements AllocationSnapshotRule {
    @Override
    public List<String> check(AllocationSnapshot item) {
        if ("".equals(item.getNotes().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
