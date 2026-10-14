package com.acme.finance.revrec.performanceobligation.ledger;

import java.util.ArrayList;
import java.util.List;

public record PerformanceObligationAdjustmentReviewerLengthRule(
        int maxLength) implements PerformanceObligationAdjustmentRule {
    @Override
    public List<String> check(PerformanceObligationAdjustment item) {
        int size = item.getReviewer().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("reviewer is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
