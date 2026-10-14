package com.acme.finance.investor.commitment.recorditem;

import java.util.Map;

public record SegmentCommitmentProfileAdjuster(Map<String, Double> factors) implements CommitmentProfileFactor {
    @Override
    public String describe() {
        return "by segment";
    }

    @Override
    public double adjust(CommitmentProfile item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
