package com.acme.finance.investor.commitment.draft;

import java.util.Map;

public record RegionCommitmentDraftAdjuster(Map<String, Double> factors) implements CommitmentDraftFactor {
    @Override
    public String describe() {
        return "by region";
    }

    @Override
    public double adjust(CommitmentDraft item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
