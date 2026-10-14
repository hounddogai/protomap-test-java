package com.acme.finance.fpna.planversion.request;

import java.util.ArrayList;
import java.util.List;

public record PlanVersionReviewTitleLengthRule(int maxLength) implements PlanVersionReviewRule {
    @Override
    public List<String> check(PlanVersionReview item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
