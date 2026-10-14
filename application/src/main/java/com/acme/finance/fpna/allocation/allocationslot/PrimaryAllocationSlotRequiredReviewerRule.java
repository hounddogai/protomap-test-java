package com.acme.finance.fpna.allocation.allocationslot;

import java.util.ArrayList;
import java.util.List;

public record PrimaryAllocationSlotRequiredReviewerRule(String message) implements PrimaryAllocationSlotRule {
    @Override
    public List<String> check(PrimaryAllocationSlot item) {
        if ("".equals(item.getReviewer().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
