package com.acme.finance.investor.nav.review;

import java.util.ArrayList;
import java.util.List;

public record NavReviewRequiredNameRule(String message) implements NavReviewRule {
    @Override
    public List<String> check(NavReview item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
