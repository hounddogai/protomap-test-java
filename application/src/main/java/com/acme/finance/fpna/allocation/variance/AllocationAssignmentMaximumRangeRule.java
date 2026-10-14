package com.acme.finance.fpna.allocation.variance;

import java.util.ArrayList;
import java.util.List;

public record AllocationAssignmentMaximumRangeRule(double min, double max) implements AllocationAssignmentRule {
    @Override
    public List<String> check(AllocationAssignment item) {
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
