package com.acme.finance.investor.capitalcall.window;

import java.util.ArrayList;
import java.util.List;

public record CapitalCallReviewRequiredCodeRule(String message) implements CapitalCallReviewRule {
    @Override
    public List<String> check(CapitalCallReview item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
