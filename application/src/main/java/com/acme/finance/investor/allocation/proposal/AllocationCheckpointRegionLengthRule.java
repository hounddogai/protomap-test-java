package com.acme.finance.investor.allocation.proposal;

import java.util.ArrayList;
import java.util.List;

public record AllocationCheckpointRegionLengthRule(int maxLength) implements AllocationCheckpointRule {
    @Override
    public List<String> check(AllocationCheckpoint item) {
        int size = item.getRegion().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("region is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
