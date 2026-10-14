package com.acme.finance.spendctl.policybreach.ledger;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPolicyBreachProposalAdjuster(double step) implements PolicyBreachProposalStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PolicyBreachProposal item, double value) {
        return Numbers.roundTo(value, step);
    }
}
