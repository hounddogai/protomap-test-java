package com.acme.finance.investor.capitalcall.request;

import java.util.ArrayList;
import java.util.List;

public record BatchedCapitalCallReviewRequiredCategoryRule(String message) implements BatchedCapitalCallReviewRule {
    @Override
    public List<String> check(BatchedCapitalCallReview item) {
        if ("".equals(item.getCategory().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
