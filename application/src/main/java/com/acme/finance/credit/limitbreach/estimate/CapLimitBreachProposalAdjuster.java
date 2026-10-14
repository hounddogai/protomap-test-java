package com.acme.finance.credit.limitbreach.estimate;

public record CapLimitBreachProposalAdjuster(double cap) implements LimitBreachProposalFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LimitBreachProposal item, double value) {
        return Math.min(value, cap);
    }
}
