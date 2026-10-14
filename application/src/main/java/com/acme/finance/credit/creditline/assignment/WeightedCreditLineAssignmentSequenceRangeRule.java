package com.acme.finance.credit.creditline.assignment;

import java.util.ArrayList;
import java.util.List;

public record WeightedCreditLineAssignmentSequenceRangeRule(
        int min,
        int max) implements WeightedCreditLineAssignmentRule {
    @Override
    public List<String> check(WeightedCreditLineAssignment item) {
        int value = item.getSequence();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("sequence %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("sequence %s is above %s", value, max));
        }
        return problems;
    }
}
