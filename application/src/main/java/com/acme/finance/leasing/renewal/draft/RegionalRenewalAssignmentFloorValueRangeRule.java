package com.acme.finance.leasing.renewal.draft;

import java.util.ArrayList;
import java.util.List;

public record RegionalRenewalAssignmentFloorValueRangeRule(
        double min,
        double max) implements RegionalRenewalAssignmentRule {
    @Override
    public List<String> check(RegionalRenewalAssignment item) {
        double value = item.getFloorValue();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("floor value %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("floor value %s is above %s", value, max));
        }
        return problems;
    }
}
