package com.acme.finance.revrec.contract.assignment;

import java.util.ArrayList;
import java.util.List;

public record WeightedContractAssignmentApprovalLimitRangeRule(
        double min,
        double max) implements WeightedContractAssignmentRule {
    @Override
    public List<String> check(WeightedContractAssignment item) {
        double value = item.getApprovalLimit();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("approval limit %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("approval limit %s is above %s", value, max));
        }
        return problems;
    }
}
