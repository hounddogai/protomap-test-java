package com.acme.finance.fpna.headcountplan.draft;

import java.util.ArrayList;
import java.util.List;

public record BatchedHeadcountPlanReviewRequiredTitleRule(String message) implements BatchedHeadcountPlanReviewRule {
    @Override
    public List<String> check(BatchedHeadcountPlanReview item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
