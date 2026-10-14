package com.acme.finance.credit.rating.exception;

import java.util.ArrayList;
import java.util.List;

public record RatingExceptionPrincipalRangeRule(double min, double max) implements RatingExceptionRule {
    @Override
    public List<String> check(RatingException item) {
        double value = item.getPrincipal();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("principal %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
