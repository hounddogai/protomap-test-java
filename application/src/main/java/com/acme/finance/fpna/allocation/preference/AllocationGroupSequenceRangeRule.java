package com.acme.finance.fpna.allocation.preference;

import java.util.ArrayList;
import java.util.List;

public record AllocationGroupSequenceRangeRule(int min, int max) implements AllocationGroupRule {
    @Override
    public List<String> check(AllocationGroup item) {
        int value = item.getSequence();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("sequence %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
