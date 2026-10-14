package com.acme.finance.investor.nav.slot;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveNavReviewCodeLengthRule(int maxLength) implements AdaptiveNavReviewRule {
    @Override
    public List<String> check(AdaptiveNavReview item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
