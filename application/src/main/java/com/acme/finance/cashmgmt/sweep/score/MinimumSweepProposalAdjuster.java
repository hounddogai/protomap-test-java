package com.acme.finance.cashmgmt.sweep.score;

public record MinimumSweepProposalAdjuster(double minimum) implements SweepProposalModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(SweepProposal item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
