package com.acme.finance.revrec.performanceobligation.budget;

import java.util.ArrayList;
import java.util.List;

public record FallbackPerformanceObligationExceptionTaxRateRangeRule(
        double min,
        double max) implements FallbackPerformanceObligationExceptionRule {
    @Override
    public List<String> check(FallbackPerformanceObligationException item) {
        double value = item.getTaxRate();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("tax rate %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("tax rate %s is above %s", value, max));
        }
        return problems;
    }
}
