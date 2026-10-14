package com.acme.finance.investor.commitment.baseline;

import java.util.Map;

public record TitleCommitmentPreferenceAdjuster(Map<String, Double> factors) implements CommitmentPreferenceAdjuster {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(CommitmentPreference item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
