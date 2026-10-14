package com.acme.finance.credit.creditline.milestone;

import java.util.ArrayList;
import java.util.List;

public record CreditLineReviewNameLengthRule(int maxLength) implements CreditLineReviewRule {
    @Override
    public List<String> check(CreditLineReview item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
