package com.acme.finance.revrec.performanceobligation.milestone;

import java.util.ArrayList;
import java.util.List;

public record LenientPerformanceObligationAgreementCodeLengthRule(
        int maxLength) implements LenientPerformanceObligationAgreementRule {
    @Override
    public List<String> check(LenientPerformanceObligationAgreement item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
