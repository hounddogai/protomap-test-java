package com.acme.finance.investor.commitment.allocation;

import java.util.Map;

public record LabelCommitmentAllocationAdjuster(Map<String, Double> factors) implements CommitmentAllocationFactor {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(CommitmentAllocation item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
