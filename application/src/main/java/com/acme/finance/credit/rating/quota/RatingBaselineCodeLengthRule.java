package com.acme.finance.credit.rating.quota;

import java.util.ArrayList;
import java.util.List;

public record RatingBaselineCodeLengthRule(int maxLength) implements RatingBaselineRule {
    @Override
    public List<String> check(RatingBaseline item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
