package com.acme.finance.regreport.filing.reservation;

import java.util.ArrayList;
import java.util.List;

public record FilingMilestoneReviewerLengthRule(int maxLength) implements FilingMilestoneRule {
    @Override
    public List<String> check(FilingMilestone item) {
        int size = item.getReviewer().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("reviewer is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
