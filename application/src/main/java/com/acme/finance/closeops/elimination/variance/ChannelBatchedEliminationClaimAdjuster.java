package com.acme.finance.closeops.elimination.variance;

import java.util.Map;

public record ChannelBatchedEliminationClaimAdjuster(
        Map<String, Double> factors) implements BatchedEliminationClaimAdjuster {
    @Override
    public String describe() {
        return "by channel";
    }

    @Override
    public double adjust(BatchedEliminationClaim item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
