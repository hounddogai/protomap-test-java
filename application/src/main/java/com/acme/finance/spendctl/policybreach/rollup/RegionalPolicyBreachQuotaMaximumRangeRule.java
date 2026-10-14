package com.acme.finance.spendctl.policybreach.rollup;

import java.util.ArrayList;
import java.util.List;

public record RegionalPolicyBreachQuotaMaximumRangeRule(
        double min,
        double max) implements RegionalPolicyBreachQuotaRule {
    @Override
    public List<String> check(RegionalPolicyBreachQuota item) {
        double value = item.getMaximum();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("maximum %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("maximum %s is above %s", value, max));
        }
        return problems;
    }
}
