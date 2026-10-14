package com.acme.finance.leasing.renewal.review;

import java.util.ArrayList;
import java.util.List;

public record RenewalReviewRequiredNotesRule(String message) implements RenewalReviewRule {
    @Override
    public List<String> check(RenewalReview item) {
        if ("".equals(item.getNotes().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
