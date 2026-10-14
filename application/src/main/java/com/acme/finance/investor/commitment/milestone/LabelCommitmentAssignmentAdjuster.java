package com.acme.finance.investor.commitment.milestone;

import java.util.Map;

public record LabelCommitmentAssignmentAdjuster(Map<String, Double> factors) implements CommitmentAssignmentStep {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(CommitmentAssignment item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
