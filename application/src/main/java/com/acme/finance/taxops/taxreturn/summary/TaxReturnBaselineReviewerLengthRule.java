package com.acme.finance.taxops.taxreturn.summary;

import java.util.ArrayList;
import java.util.List;

public record TaxReturnBaselineReviewerLengthRule(int maxLength) implements TaxReturnBaselineRule {
    @Override
    public List<String> check(TaxReturnBaseline item) {
        int size = item.getReviewer().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("reviewer is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
