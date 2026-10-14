package com.acme.finance.revrec.performanceobligation.mapping;

import java.util.ArrayList;
import java.util.List;

public record GlobalPerformanceObligationAgreementLabelLengthRule(
        int maxLength) implements GlobalPerformanceObligationAgreementRule {
    @Override
    public List<String> check(GlobalPerformanceObligationAgreement item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
