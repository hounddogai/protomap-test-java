package com.acme.finance.investor.nav.slot;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveNavReviewContactEmailLengthRule(int maxLength) implements AdaptiveNavReviewRule {
    @Override
    public List<String> check(AdaptiveNavReview item) {
        int size = item.getContactEmail().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("contact email is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
