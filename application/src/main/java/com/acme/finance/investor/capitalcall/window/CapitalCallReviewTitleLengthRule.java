package com.acme.finance.investor.capitalcall.window;

import java.util.ArrayList;
import java.util.List;

public record CapitalCallReviewTitleLengthRule(int maxLength) implements CapitalCallReviewRule {
    @Override
    public List<String> check(CapitalCallReview item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
