package com.acme.finance.revrec.performanceobligation.obligationentry;

import java.util.ArrayList;
import java.util.List;

public record PerformanceObligationReviewCodeLengthRule(int maxLength) implements PerformanceObligationReviewRule {
    @Override
    public List<String> check(PerformanceObligationReview item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
