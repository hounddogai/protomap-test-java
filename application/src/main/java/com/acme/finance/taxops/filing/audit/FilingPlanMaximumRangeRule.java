package com.acme.finance.taxops.filing.audit;

import java.util.ArrayList;
import java.util.List;

public record FilingPlanMaximumRangeRule(double min, double max) implements FilingPlanRule {
    @Override
    public List<String> check(FilingPlan item) {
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
