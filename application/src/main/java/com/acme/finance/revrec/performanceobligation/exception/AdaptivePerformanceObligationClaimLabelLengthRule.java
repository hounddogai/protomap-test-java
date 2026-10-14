package com.acme.finance.revrec.performanceobligation.exception;

import java.util.ArrayList;
import java.util.List;

public record AdaptivePerformanceObligationClaimLabelLengthRule(
        int maxLength) implements AdaptivePerformanceObligationClaimRule {
    @Override
    public List<String> check(AdaptivePerformanceObligationClaim item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
