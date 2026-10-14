package com.acme.finance.revrec.performanceobligation.obligationentry;

import java.util.ArrayList;
import java.util.List;

public record PerformanceObligationReviewEntityCodeLengthRule(
        int maxLength) implements PerformanceObligationReviewRule {
    @Override
    public List<String> check(PerformanceObligationReview item) {
        int size = item.getEntityCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("entity code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
