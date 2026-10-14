package com.acme.finance.investor.nav.review;

import java.util.ArrayList;
import java.util.List;

public record NavReviewAttemptsRangeRule(int min, int max) implements NavReviewRule {
    @Override
    public List<String> check(NavReview item) {
        int value = item.getAttempts();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("attempts %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
