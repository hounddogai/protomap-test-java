package com.acme.finance.taxops.taxreturn.returnpolicy;

import java.util.ArrayList;
import java.util.List;

public record ScheduledTaxReturnReviewLabelLengthRule(int maxLength) implements ScheduledTaxReturnReviewRule {
    @Override
    public List<String> check(ScheduledTaxReturnReview item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
