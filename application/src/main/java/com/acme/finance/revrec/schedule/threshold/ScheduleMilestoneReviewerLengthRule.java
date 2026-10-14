package com.acme.finance.revrec.schedule.threshold;

import java.util.ArrayList;
import java.util.List;

public record ScheduleMilestoneReviewerLengthRule(int maxLength) implements ScheduleMilestoneRule {
    @Override
    public List<String> check(ScheduleMilestone item) {
        int size = item.getReviewer().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("reviewer is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
