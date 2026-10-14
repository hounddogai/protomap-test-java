package com.acme.finance.leasing.rightofuse.digest;

import java.util.ArrayList;
import java.util.List;

public record RollingRightOfUseMilestoneReviewerLengthRule(int maxLength) implements RollingRightOfUseMilestoneRule {
    @Override
    public List<String> check(RollingRightOfUseMilestone item) {
        int size = item.getReviewer().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("reviewer is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
