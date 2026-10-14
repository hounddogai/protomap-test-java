package com.acme.finance.credit.rating.ratingwindow;

import java.util.ArrayList;
import java.util.List;

public record LenientRatingWindowReviewerLengthRule(int maxLength) implements LenientRatingWindowRule {
    @Override
    public List<String> check(LenientRatingWindow item) {
        int size = item.getReviewer().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("reviewer is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
