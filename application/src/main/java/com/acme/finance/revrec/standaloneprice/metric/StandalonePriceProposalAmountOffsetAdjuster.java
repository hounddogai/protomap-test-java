package com.acme.finance.revrec.standaloneprice.metric;

public record StandalonePriceProposalAmountOffsetAdjuster(double weight) implements StandalonePriceProposalStep {
    @Override
    public String describe() {
        return String.format("plus amount times %s", weight);
    }

    @Override
    public double adjust(StandalonePriceProposal item, double value) {
        return value + item.getAmount() * weight;
    }
}
