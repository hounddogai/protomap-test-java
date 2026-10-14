package com.acme.finance.investor.capitalcall.request;

import java.util.ArrayList;
import java.util.List;

public record BatchedCapitalCallReviewCategoryLengthRule(int maxLength) implements BatchedCapitalCallReviewRule {
    @Override
    public List<String> check(BatchedCapitalCallReview item) {
        int size = item.getCategory().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("category is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
