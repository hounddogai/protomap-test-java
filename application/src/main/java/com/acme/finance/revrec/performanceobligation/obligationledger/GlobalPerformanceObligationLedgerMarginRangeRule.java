package com.acme.finance.revrec.performanceobligation.obligationledger;

import java.util.ArrayList;
import java.util.List;

public record GlobalPerformanceObligationLedgerMarginRangeRule(
        double min,
        double max) implements GlobalPerformanceObligationLedgerRule {
    @Override
    public List<String> check(GlobalPerformanceObligationLedger item) {
        double value = item.getMargin();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("margin %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("margin %s is above %s", value, max));
        }
        return problems;
    }
}
