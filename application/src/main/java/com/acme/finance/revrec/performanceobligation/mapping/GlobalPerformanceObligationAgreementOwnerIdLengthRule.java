package com.acme.finance.revrec.performanceobligation.mapping;

import java.util.ArrayList;
import java.util.List;

public record GlobalPerformanceObligationAgreementOwnerIdLengthRule(
        int maxLength) implements GlobalPerformanceObligationAgreementRule {
    @Override
    public List<String> check(GlobalPerformanceObligationAgreement item) {
        int size = item.getOwnerId().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("owner id is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
