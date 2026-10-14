package com.acme.finance.spendctl.policybreach.ledger;

public record CapPolicyBreachProposalAdjuster(double cap) implements PolicyBreachProposalStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PolicyBreachProposal item, double value) {
        return Math.min(value, cap);
    }
}
