package com.acme.finance.revrec.performanceobligation.obligationentry;

import java.util.ArrayList;
import java.util.List;

public record PerformanceObligationExceptionValueDateRangeRule(
        int min,
        int max) implements PerformanceObligationExceptionRule {
    @Override
    public List<String> check(PerformanceObligationException item) {
        int value = item.getValueDate();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("value date %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("value date %s is above %s", value, max));
        }
        return problems;
    }
}
