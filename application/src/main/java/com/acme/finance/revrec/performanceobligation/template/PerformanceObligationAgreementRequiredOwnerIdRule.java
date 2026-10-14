package com.acme.finance.revrec.performanceobligation.template;

import java.util.ArrayList;
import java.util.List;

public record PerformanceObligationAgreementRequiredOwnerIdRule(
        String message) implements PerformanceObligationAgreementRule {
    @Override
    public List<String> check(PerformanceObligationAgreement item) {
        if ("".equals(item.getOwnerId().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
