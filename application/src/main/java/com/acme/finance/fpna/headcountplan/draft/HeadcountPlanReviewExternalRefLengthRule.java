package com.acme.finance.fpna.headcountplan.draft;

import java.util.ArrayList;
import java.util.List;

public record HeadcountPlanReviewExternalRefLengthRule(int maxLength) implements HeadcountPlanReviewRule {
    @Override
    public List<String> check(HeadcountPlanReview item) {
        int size = item.getExternalRef().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("external ref is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
