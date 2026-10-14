package com.acme.finance.revrec.performanceobligation.mapping;

import java.util.ArrayList;
import java.util.List;

public record GlobalPerformanceObligationAgreementRequiredLabelRule(
        String message) implements GlobalPerformanceObligationAgreementRule {
    @Override
    public List<String> check(GlobalPerformanceObligationAgreement item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
