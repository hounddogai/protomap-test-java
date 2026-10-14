package com.acme.finance.taxops.withholding.review;

import java.util.ArrayList;
import java.util.List;

public record WithholdingReviewExternalRefLengthRule(int maxLength) implements WithholdingReviewRule {
    @Override
    public List<String> check(WithholdingReview item) {
        int size = item.getExternalRef().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("external ref is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
