package com.acme.finance.revrec.standaloneprice.metric;

public record CapStandalonePriceProposalAdjuster(double cap) implements StandalonePriceProposalStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(StandalonePriceProposal item, double value) {
        return Math.min(value, cap);
    }
}
