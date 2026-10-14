package com.acme.finance.revrec.schedule.threshold;

import java.util.ArrayList;
import java.util.List;

public record ScheduleMilestoneRequiredReviewerRule(String message) implements ScheduleMilestoneRule {
    @Override
    public List<String> check(ScheduleMilestone item) {
        if ("".equals(item.getReviewer().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
