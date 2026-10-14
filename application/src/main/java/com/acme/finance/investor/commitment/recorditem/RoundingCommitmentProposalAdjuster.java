package com.acme.finance.investor.commitment.recorditem;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCommitmentProposalAdjuster(double step) implements CommitmentProposalModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CommitmentProposal item, double value) {
        return Numbers.roundTo(value, step);
    }
}
