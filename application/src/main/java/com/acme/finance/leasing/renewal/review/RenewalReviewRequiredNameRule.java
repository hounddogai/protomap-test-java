package com.acme.finance.leasing.renewal.review;

import java.util.ArrayList;
import java.util.List;

public record RenewalReviewRequiredNameRule(String message) implements RenewalReviewRule {
    @Override
    public List<String> check(RenewalReview item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
