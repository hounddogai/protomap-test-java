package com.acme.finance.credit.rating.rule;

import java.util.ArrayList;
import java.util.List;

public record RatingMappingSummaryLengthRule(int maxLength) implements RatingMappingRule {
    @Override
    public List<String> check(RatingMapping item) {
        int size = item.getSummary().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("summary is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
