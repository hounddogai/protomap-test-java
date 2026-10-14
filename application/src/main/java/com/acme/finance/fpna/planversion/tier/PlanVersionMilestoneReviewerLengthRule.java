package com.acme.finance.fpna.planversion.tier;

import java.util.ArrayList;
import java.util.List;

public record PlanVersionMilestoneReviewerLengthRule(int maxLength) implements PlanVersionMilestoneRule {
    @Override
    public List<String> check(PlanVersionMilestone item) {
        int size = item.getReviewer().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("reviewer is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
