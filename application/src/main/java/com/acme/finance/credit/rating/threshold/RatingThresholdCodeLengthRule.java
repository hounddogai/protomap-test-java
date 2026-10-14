package com.acme.finance.credit.rating.threshold;

import java.util.ArrayList;
import java.util.List;

public record RatingThresholdCodeLengthRule(int maxLength) implements RatingThresholdRule {
    @Override
    public List<String> check(RatingThreshold item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
