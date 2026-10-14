package com.acme.finance.revrec.deferral.review;

import java.util.ArrayList;
import java.util.List;

public record DeferralReviewNameLengthRule(int maxLength) implements DeferralReviewRule {
    @Override
    public List<String> check(DeferralReview item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
