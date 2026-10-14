package com.acme.finance.revrec.performanceobligation.mapping;

import java.util.ArrayList;
import java.util.List;

public record GlobalPerformanceObligationAgreementRequiredSourceRule(
        String message) implements GlobalPerformanceObligationAgreementRule {
    @Override
    public List<String> check(GlobalPerformanceObligationAgreement item) {
        if ("".equals(item.getSource().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
