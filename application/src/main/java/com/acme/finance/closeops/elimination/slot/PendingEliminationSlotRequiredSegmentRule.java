package com.acme.finance.closeops.elimination.slot;

import java.util.ArrayList;
import java.util.List;

public record PendingEliminationSlotRequiredSegmentRule(String message) implements PendingEliminationSlotRule {
    @Override
    public List<String> check(PendingEliminationSlot item) {
        if ("".equals(item.getSegment().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
