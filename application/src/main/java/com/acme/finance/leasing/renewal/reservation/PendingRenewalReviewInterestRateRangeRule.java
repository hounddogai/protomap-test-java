package com.acme.finance.leasing.renewal.reservation;

import java.util.ArrayList;
import java.util.List;

public record PendingRenewalReviewInterestRateRangeRule(double min, double max) implements PendingRenewalReviewRule {
    @Override
    public List<String> check(PendingRenewalReview item) {
        double value = item.getInterestRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("interest rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
