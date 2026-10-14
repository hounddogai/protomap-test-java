package com.acme.finance.investor.commitment.proposal;

import java.util.Map;

public record CategoryPendingCommitmentWindowAdjuster(
        Map<String, Double> factors) implements PendingCommitmentWindowStep {
    @Override
    public String describe() {
        return "by category";
    }

    @Override
    public double adjust(PendingCommitmentWindow item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
