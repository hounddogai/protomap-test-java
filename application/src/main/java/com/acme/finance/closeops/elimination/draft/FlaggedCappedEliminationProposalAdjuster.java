package com.acme.finance.closeops.elimination.draft;

import com.acme.finance.kit.flags.Registry;

public record FlaggedCappedEliminationProposalAdjuster(
        Registry flags,
        String flag,
        double percent) implements CappedEliminationProposalModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(CappedEliminationProposal item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
