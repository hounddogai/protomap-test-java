package com.acme.finance.investor.commitment.threshold;

import java.util.Map;

public record TitleCommitmentLedgerAdjuster(Map<String, Double> factors) implements CommitmentLedgerStep {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(CommitmentLedger item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
