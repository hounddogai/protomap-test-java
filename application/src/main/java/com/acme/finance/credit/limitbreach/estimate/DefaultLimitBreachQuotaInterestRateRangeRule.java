package com.acme.finance.credit.limitbreach.estimate;

import java.util.ArrayList;
import java.util.List;

public record DefaultLimitBreachQuotaInterestRateRangeRule(
        double min,
        double max) implements DefaultLimitBreachQuotaRule {
    @Override
    public List<String> check(DefaultLimitBreachQuota item) {
        double value = item.getInterestRate();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("interest rate %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("interest rate %s is above %s", value, max));
        }
        return problems;
    }
}
