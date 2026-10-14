package com.acme.finance.credit.rating.exception;

import java.util.ArrayList;
import java.util.List;

public record RatingExceptionLimitRangeRule(int min, int max) implements RatingExceptionRule {
    @Override
    public List<String> check(RatingException item) {
        int value = item.getLimit();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("limit %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
