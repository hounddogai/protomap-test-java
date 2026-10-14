package com.acme.finance.revrec.billing.score;

import java.util.ArrayList;
import java.util.List;

public record BillingScoreMaximumRangeRule(double min, double max) implements BillingScoreRule {
    @Override
    public List<String> check(BillingScore item) {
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
