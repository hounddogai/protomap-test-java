package com.acme.finance.revrec.performanceobligation.cycle;

import java.util.ArrayList;
import java.util.List;

public record PendingPerformanceObligationAgreementWindowDaysRangeRule(
        int min,
        int max) implements PendingPerformanceObligationAgreementRule {
    @Override
    public List<String> check(PendingPerformanceObligationAgreement item) {
        int value = item.getWindowDays();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("window days %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
