package com.acme.finance.investor.commitment.recorditem;

import java.util.Map;

public record TitleCommitmentProposalAdjuster(Map<String, Double> factors) implements CommitmentProposalModifier {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(CommitmentProposal item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
