package com.acme.finance.leasing.renewal.review;

import java.util.ArrayList;
import java.util.List;

public record RenewalReviewAmountRangeRule(double min, double max) implements RenewalReviewRule {
    @Override
    public List<String> check(RenewalReview item) {
        double value = item.getAmount();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("amount %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
