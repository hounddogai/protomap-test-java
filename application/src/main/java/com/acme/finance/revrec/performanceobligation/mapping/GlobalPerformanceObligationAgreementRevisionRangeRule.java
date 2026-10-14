package com.acme.finance.revrec.performanceobligation.mapping;

import java.util.ArrayList;
import java.util.List;

public record GlobalPerformanceObligationAgreementRevisionRangeRule(
        int min,
        int max) implements GlobalPerformanceObligationAgreementRule {
    @Override
    public List<String> check(GlobalPerformanceObligationAgreement item) {
        int value = item.getRevision();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("revision %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("revision %s is above %s", value, max));
        }
        return problems;
    }
}
