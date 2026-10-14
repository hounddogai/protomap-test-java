package com.acme.finance.credit.rating.ratingwindow;

import java.util.ArrayList;
import java.util.List;

public record LenientRatingWindowRequiredReviewerRule(String message) implements LenientRatingWindowRule {
    @Override
    public List<String> check(LenientRatingWindow item) {
        if ("".equals(item.getReviewer().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
