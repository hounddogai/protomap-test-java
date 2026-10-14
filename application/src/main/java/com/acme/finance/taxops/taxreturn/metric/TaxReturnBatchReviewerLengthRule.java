package com.acme.finance.taxops.taxreturn.metric;

import java.util.ArrayList;
import java.util.List;

public record TaxReturnBatchReviewerLengthRule(int maxLength) implements TaxReturnBatchRule {
    @Override
    public List<String> check(TaxReturnBatch item) {
        int size = item.getReviewer().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("reviewer is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
