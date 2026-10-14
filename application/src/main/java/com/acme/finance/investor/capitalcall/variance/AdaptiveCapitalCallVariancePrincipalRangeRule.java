package com.acme.finance.investor.capitalcall.variance;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveCapitalCallVariancePrincipalRangeRule(
        double min,
        double max) implements AdaptiveCapitalCallVarianceRule {
    @Override
    public List<String> check(AdaptiveCapitalCallVariance item) {
        double value = item.getPrincipal();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("principal %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("principal %s is above %s", value, max));
        }
        return problems;
    }
}
