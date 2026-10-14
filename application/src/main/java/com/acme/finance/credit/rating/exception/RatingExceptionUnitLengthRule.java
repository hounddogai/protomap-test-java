package com.acme.finance.credit.rating.exception;

import java.util.ArrayList;
import java.util.List;

public record RatingExceptionUnitLengthRule(int maxLength) implements RatingExceptionRule {
    @Override
    public List<String> check(RatingException item) {
        int size = item.getUnit().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("unit is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
