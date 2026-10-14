package com.acme.finance.credit.creditline.assignment;

import java.util.ArrayList;
import java.util.List;

public record WeightedCreditLineAssignmentRateRangeRule(
        double min,
        double max) implements WeightedCreditLineAssignmentRule {
    @Override
    public List<String> check(WeightedCreditLineAssignment item) {
        double value = item.getRate();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("rate %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("rate %s is above %s", value, max));
        }
        return problems;
    }
}
