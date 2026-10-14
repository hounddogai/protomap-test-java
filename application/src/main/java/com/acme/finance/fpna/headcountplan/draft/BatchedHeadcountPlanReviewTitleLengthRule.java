package com.acme.finance.fpna.headcountplan.draft;

import java.util.ArrayList;
import java.util.List;

public record BatchedHeadcountPlanReviewTitleLengthRule(int maxLength) implements BatchedHeadcountPlanReviewRule {
    @Override
    public List<String> check(BatchedHeadcountPlanReview item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
