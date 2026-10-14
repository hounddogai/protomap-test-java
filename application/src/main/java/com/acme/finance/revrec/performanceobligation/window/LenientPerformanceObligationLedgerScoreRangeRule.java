package com.acme.finance.revrec.performanceobligation.window;

import java.util.ArrayList;
import java.util.List;

public record LenientPerformanceObligationLedgerScoreRangeRule(
        double min,
        double max) implements LenientPerformanceObligationLedgerRule {
    @Override
    public List<String> check(LenientPerformanceObligationLedger item) {
        double value = item.getScore();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("score %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("score %s is above %s", value, max));
        }
        return problems;
    }
}
