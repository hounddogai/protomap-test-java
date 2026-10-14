package com.acme.finance.closeops.elimination.draft;

public record PercentCappedEliminationProposalAdjuster(double percent) implements CappedEliminationProposalModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(CappedEliminationProposal item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
