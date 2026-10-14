package com.acme.finance.investor.nav.review;

import java.util.ArrayList;
import java.util.List;

public record NavReviewFxRateRangeRule(double min, double max) implements NavReviewRule {
    @Override
    public List<String> check(NavReview item) {
        double value = item.getFxRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("fx rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
