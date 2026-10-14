package com.acme.finance.closeops.accrual.ledger;

import java.util.ArrayList;
import java.util.List;

public record AccrualReviewThresholdRangeRule(double min, double max) implements AccrualReviewRule {
    @Override
    public List<String> check(AccrualReview item) {
        double value = item.getThreshold();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("threshold %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
