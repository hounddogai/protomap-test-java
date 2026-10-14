package com.acme.finance.closeops.consolidation.review;

import java.util.ArrayList;
import java.util.List;

public record ConsolidationReviewNameLengthRule(int maxLength) implements ConsolidationReviewRule {
    @Override
    public List<String> check(ConsolidationReview item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
