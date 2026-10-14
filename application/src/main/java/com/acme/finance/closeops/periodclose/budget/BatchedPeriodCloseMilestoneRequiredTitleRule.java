package com.acme.finance.closeops.periodclose.budget;

import java.util.ArrayList;
import java.util.List;

public record BatchedPeriodCloseMilestoneRequiredTitleRule(String message) implements BatchedPeriodCloseMilestoneRule {
    @Override
    public List<String> check(BatchedPeriodCloseMilestone item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
