package com.acme.finance.investor.commitment.reservation;

import java.util.Map;

public record TitleGlobalCommitmentProposalAdjuster(
        Map<String, Double> factors) implements GlobalCommitmentProposalAdjuster {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(GlobalCommitmentProposal item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
