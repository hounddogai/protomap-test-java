package com.acme.finance.revrec.performanceobligation.exception;

import java.util.ArrayList;
import java.util.List;

public record GlobalPerformanceObligationExceptionCapacityRangeRule(
        int min,
        int max) implements GlobalPerformanceObligationExceptionRule {
    @Override
    public List<String> check(GlobalPerformanceObligationException item) {
        int value = item.getCapacity();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("capacity %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("capacity %s is above %s", value, max));
        }
        return problems;
    }
}
