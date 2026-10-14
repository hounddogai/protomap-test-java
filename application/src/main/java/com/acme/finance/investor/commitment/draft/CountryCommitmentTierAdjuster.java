package com.acme.finance.investor.commitment.draft;

import java.util.Map;

public record CountryCommitmentTierAdjuster(Map<String, Double> factors) implements CommitmentTierFactor {
    @Override
    public String describe() {
        return "by country";
    }

    @Override
    public double adjust(CommitmentTier item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
