package com.acme.finance.closeops.periodclose.budget;

import java.util.ArrayList;
import java.util.List;

public record BatchedPeriodCloseMilestonePinnedGuardRule(int limit) implements BatchedPeriodCloseMilestoneRule {
    @Override
    public List<String> check(BatchedPeriodCloseMilestone item) {
        if (item.isPinned() && item.getDurationMinutes() > limit) {
            return new ArrayList<>(List.of(
                    String.format("duration minutes %s exceeds %s while pinned", item.getDurationMinutes(), limit)));
        }
        return new ArrayList<>();
    }
}
