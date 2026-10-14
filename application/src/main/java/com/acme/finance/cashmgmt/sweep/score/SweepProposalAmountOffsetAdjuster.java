package com.acme.finance.cashmgmt.sweep.score;

public record SweepProposalAmountOffsetAdjuster(double weight) implements SweepProposalModifier {
    @Override
    public String describe() {
        return String.format("plus amount times %s", weight);
    }

    @Override
    public double adjust(SweepProposal item, double value) {
        return value + item.getAmount() * weight;
    }
}
