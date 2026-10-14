package com.acme.finance.fpna.headcountplan.draft;

import java.util.ArrayList;
import java.util.List;

public record HeadcountPlanReviewRequiredSegmentRule(String message) implements HeadcountPlanReviewRule {
    @Override
    public List<String> check(HeadcountPlanReview item) {
        if ("".equals(item.getSegment().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
