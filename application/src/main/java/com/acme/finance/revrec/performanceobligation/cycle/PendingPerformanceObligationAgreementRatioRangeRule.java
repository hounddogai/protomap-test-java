package com.acme.finance.revrec.performanceobligation.cycle;

import java.util.ArrayList;
import java.util.List;

public record PendingPerformanceObligationAgreementRatioRangeRule(
        double min,
        double max) implements PendingPerformanceObligationAgreementRule {
    @Override
    public List<String> check(PendingPerformanceObligationAgreement item) {
        double value = item.getRatio();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("ratio %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
