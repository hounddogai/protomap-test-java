package com.acme.finance.credit.limitbreach.snapshot;

import java.util.ArrayList;
import java.util.List;

public record LimitBreachSegmentRequiredReviewerRule(String message) implements LimitBreachSegmentRule {
    @Override
    public List<String> check(LimitBreachSegment item) {
        if ("".equals(item.getReviewer().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
