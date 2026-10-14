package com.acme.finance.investor.commitment.mapping;

import java.util.Map;

public record SourceCommitmentQuotaAdjuster(Map<String, Double> factors) implements CommitmentQuotaAdjuster {
    @Override
    public String describe() {
        return "by source";
    }

    @Override
    public double adjust(CommitmentQuota item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
