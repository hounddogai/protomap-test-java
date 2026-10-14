package com.acme.finance.investor.allocation.proposal;

import java.util.ArrayList;
import java.util.List;

public record AllocationCheckpointVisibleGuardRule(int limit) implements AllocationCheckpointRule {
    @Override
    public List<String> check(AllocationCheckpoint item) {
        if (item.isVisible() && item.getGraceDays() > limit) {
            return new ArrayList<>(List.of(
                    String.format("grace days %s exceeds %s while visible", item.getGraceDays(), limit)));
        }
        return new ArrayList<>();
    }
}
