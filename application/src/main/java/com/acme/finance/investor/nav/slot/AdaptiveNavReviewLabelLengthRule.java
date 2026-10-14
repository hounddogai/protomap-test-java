package com.acme.finance.investor.nav.slot;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveNavReviewLabelLengthRule(int maxLength) implements AdaptiveNavReviewRule {
    @Override
    public List<String> check(AdaptiveNavReview item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
