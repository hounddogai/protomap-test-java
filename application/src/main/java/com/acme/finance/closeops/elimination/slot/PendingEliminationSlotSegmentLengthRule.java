package com.acme.finance.closeops.elimination.slot;

import java.util.ArrayList;
import java.util.List;

public record PendingEliminationSlotSegmentLengthRule(int maxLength) implements PendingEliminationSlotRule {
    @Override
    public List<String> check(PendingEliminationSlot item) {
        int size = item.getSegment().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("segment is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
