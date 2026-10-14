package com.acme.finance.revrec.performanceobligation.obligationentry;

import java.util.ArrayList;
import java.util.List;

public record PerformanceObligationReviewNameLengthRule(int maxLength) implements PerformanceObligationReviewRule {
    @Override
    public List<String> check(PerformanceObligationReview item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
