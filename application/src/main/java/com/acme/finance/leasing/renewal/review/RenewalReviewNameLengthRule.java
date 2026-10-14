package com.acme.finance.leasing.renewal.review;

import java.util.ArrayList;
import java.util.List;

public record RenewalReviewNameLengthRule(int maxLength) implements RenewalReviewRule {
    @Override
    public List<String> check(RenewalReview item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
