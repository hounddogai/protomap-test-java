package com.acme.finance.taxops.taxreturn.assignment;

import java.util.ArrayList;
import java.util.List;

public record LegacyTaxReturnReviewDescriptionLengthRule(int maxLength) implements LegacyTaxReturnReviewRule {
    @Override
    public List<String> check(LegacyTaxReturnReview item) {
        int size = item.getDescription().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("description is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
