package com.acme.finance.closeops.consolidation.segment;

import java.util.Map;

public record ChannelConsolidationClaimAdjuster(Map<String, Double> factors) implements ConsolidationClaimStep {
    @Override
    public String describe() {
        return "by channel";
    }

    @Override
    public double adjust(ConsolidationClaim item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
