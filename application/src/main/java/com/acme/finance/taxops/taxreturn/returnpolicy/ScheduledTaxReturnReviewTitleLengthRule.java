package com.acme.finance.taxops.taxreturn.returnpolicy;

import java.util.ArrayList;
import java.util.List;

public record ScheduledTaxReturnReviewTitleLengthRule(int maxLength) implements ScheduledTaxReturnReviewRule {
    @Override
    public List<String> check(ScheduledTaxReturnReview item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
