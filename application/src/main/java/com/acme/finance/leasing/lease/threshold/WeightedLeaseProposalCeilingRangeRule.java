package com.acme.finance.leasing.lease.threshold;

import java.util.ArrayList;
import java.util.List;

public record WeightedLeaseProposalCeilingRangeRule(double min, double max) implements WeightedLeaseProposalRule {
    @Override
    public List<String> check(WeightedLeaseProposal item) {
        double value = item.getCeiling();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("ceiling %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("ceiling %s is above %s", value, max));
        }
        return problems;
    }
}
