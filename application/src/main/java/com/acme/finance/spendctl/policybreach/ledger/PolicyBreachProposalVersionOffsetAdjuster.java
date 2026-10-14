package com.acme.finance.spendctl.policybreach.ledger;

public record PolicyBreachProposalVersionOffsetAdjuster(double weight) implements PolicyBreachProposalStep {
    @Override
    public String describe() {
        return String.format("plus version times %s", weight);
    }

    @Override
    public double adjust(PolicyBreachProposal item, double value) {
        return value + (double) item.getVersion() * weight;
    }
}
