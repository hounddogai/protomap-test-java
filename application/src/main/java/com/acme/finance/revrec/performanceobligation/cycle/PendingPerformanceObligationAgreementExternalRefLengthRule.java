package com.acme.finance.revrec.performanceobligation.cycle;

import java.util.ArrayList;
import java.util.List;

public record PendingPerformanceObligationAgreementExternalRefLengthRule(
        int maxLength) implements PendingPerformanceObligationAgreementRule {
    @Override
    public List<String> check(PendingPerformanceObligationAgreement item) {
        int size = item.getExternalRef().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("external ref is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
