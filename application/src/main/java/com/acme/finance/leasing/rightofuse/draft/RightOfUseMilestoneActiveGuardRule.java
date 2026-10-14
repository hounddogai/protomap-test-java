package com.acme.finance.leasing.rightofuse.draft;

import java.util.ArrayList;
import java.util.List;

public record RightOfUseMilestoneActiveGuardRule(double limit) implements RightOfUseMilestoneRule {
    @Override
    public List<String> check(RightOfUseMilestone item) {
        if (item.isActive() && item.getMargin() > limit) {
            return new ArrayList<>(List.of(
                    String.format("margin %s exceeds %s while active", item.getMargin(), limit)));
        }
        return new ArrayList<>();
    }
}
