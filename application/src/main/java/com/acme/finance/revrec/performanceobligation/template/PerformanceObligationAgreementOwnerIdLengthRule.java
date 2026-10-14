package com.acme.finance.revrec.performanceobligation.template;

import java.util.ArrayList;
import java.util.List;

public record PerformanceObligationAgreementOwnerIdLengthRule(
        int maxLength) implements PerformanceObligationAgreementRule {
    @Override
    public List<String> check(PerformanceObligationAgreement item) {
        int size = item.getOwnerId().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("owner id is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
