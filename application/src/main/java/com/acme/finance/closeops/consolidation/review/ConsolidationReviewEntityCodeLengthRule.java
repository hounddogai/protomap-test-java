package com.acme.finance.closeops.consolidation.review;

import java.util.ArrayList;
import java.util.List;

public record ConsolidationReviewEntityCodeLengthRule(int maxLength) implements ConsolidationReviewRule {
    @Override
    public List<String> check(ConsolidationReview item) {
        int size = item.getEntityCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("entity code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
