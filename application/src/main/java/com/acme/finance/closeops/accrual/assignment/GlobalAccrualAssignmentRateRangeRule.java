package com.acme.finance.closeops.accrual.assignment;

import java.util.ArrayList;
import java.util.List;

public record GlobalAccrualAssignmentRateRangeRule(double min, double max) implements GlobalAccrualAssignmentRule {
    @Override
    public List<String> check(GlobalAccrualAssignment item) {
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
