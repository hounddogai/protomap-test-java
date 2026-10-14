package com.acme.finance.investor.commitment.recorditem;

import com.acme.finance.kit.flags.Registry;

public record FlaggedCommitmentProposalAdjuster(
        Registry flags,
        String flag,
        double percent) implements CommitmentProposalModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(CommitmentProposal item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
