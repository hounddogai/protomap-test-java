package com.acme.finance.investor.nav.proposal;

public record LegacyNavProposalRateOffsetAdjuster(double weight) implements LegacyNavProposalModifier {
    @Override
    public String describe() {
        return String.format("plus rate times %s", weight);
    }

    @Override
    public double adjust(LegacyNavProposal item, double value) {
        return value + item.getRate() * weight;
    }
}
