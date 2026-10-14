package com.acme.finance.investor.commitment.reservation;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingGlobalCommitmentProposalAdjuster(double step) implements GlobalCommitmentProposalAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(GlobalCommitmentProposal item, double value) {
        return Numbers.roundTo(value, step);
    }
}
