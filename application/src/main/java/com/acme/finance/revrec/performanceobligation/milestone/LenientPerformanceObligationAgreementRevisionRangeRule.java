package com.acme.finance.revrec.performanceobligation.milestone;

import java.util.ArrayList;
import java.util.List;

public record LenientPerformanceObligationAgreementRevisionRangeRule(
        int min,
        int max) implements LenientPerformanceObligationAgreementRule {
    @Override
    public List<String> check(LenientPerformanceObligationAgreement item) {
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
