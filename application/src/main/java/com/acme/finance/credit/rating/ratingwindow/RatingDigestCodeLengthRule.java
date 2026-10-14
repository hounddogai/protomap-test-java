package com.acme.finance.credit.rating.ratingwindow;

import java.util.ArrayList;
import java.util.List;

public record RatingDigestCodeLengthRule(int maxLength) implements RatingDigestRule {
    @Override
    public List<String> check(RatingDigest item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
