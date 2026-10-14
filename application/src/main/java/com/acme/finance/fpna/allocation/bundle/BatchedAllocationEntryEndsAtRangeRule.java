package com.acme.finance.fpna.allocation.bundle;

import java.util.ArrayList;
import java.util.List;

public record BatchedAllocationEntryEndsAtRangeRule(int min, int max) implements BatchedAllocationEntryRule {
    @Override
    public List<String> check(BatchedAllocationEntry item) {
        int value = item.getEndsAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("ends at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
