package com.acme.finance.investor.distribution.proposal;

import java.util.ArrayList;
import java.util.List;

public record DistributionMilestoneVisibleGuardRule(int limit) implements DistributionMilestoneRule {
    @Override
    public List<String> check(DistributionMilestone item) {
        if (item.isVisible() && item.getUpdatedAt() > limit) {
            return new ArrayList<>(List.of(
                    String.format("updated at %s exceeds %s while visible", item.getUpdatedAt(), limit)));
        }
        return new ArrayList<>();
    }
}
