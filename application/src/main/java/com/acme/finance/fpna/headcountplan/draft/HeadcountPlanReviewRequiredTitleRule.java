package com.acme.finance.fpna.headcountplan.draft;

import java.util.ArrayList;
import java.util.List;

public record HeadcountPlanReviewRequiredTitleRule(String message) implements HeadcountPlanReviewRule {
    @Override
    public List<String> check(HeadcountPlanReview item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
