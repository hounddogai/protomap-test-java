package com.acme.finance.investor.capitalcall.variance;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveCapitalCallVarianceAttemptsRangeRule(
        int min,
        int max) implements AdaptiveCapitalCallVarianceRule {
    @Override
    public List<String> check(AdaptiveCapitalCallVariance item) {
        int value = item.getAttempts();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("attempts %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("attempts %s is above %s", value, max));
        }
        return problems;
    }
}
