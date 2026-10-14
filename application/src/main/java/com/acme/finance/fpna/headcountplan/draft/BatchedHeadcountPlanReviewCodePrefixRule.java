package com.acme.finance.fpna.headcountplan.draft;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record BatchedHeadcountPlanReviewCodePrefixRule(String prefix) implements BatchedHeadcountPlanReviewRule {
    @Override
    public List<String> check(BatchedHeadcountPlanReview item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
