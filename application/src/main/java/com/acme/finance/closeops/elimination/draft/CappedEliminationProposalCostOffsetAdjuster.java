package com.acme.finance.closeops.elimination.draft;

public record CappedEliminationProposalCostOffsetAdjuster(double weight) implements CappedEliminationProposalModifier {
    @Override
    public String describe() {
        return String.format("plus cost times %s", weight);
    }

    @Override
    public double adjust(CappedEliminationProposal item, double value) {
        return value + item.getCost() * weight;
    }
}
