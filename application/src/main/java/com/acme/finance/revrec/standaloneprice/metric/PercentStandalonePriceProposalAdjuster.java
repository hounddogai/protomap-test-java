package com.acme.finance.revrec.standaloneprice.metric;

public record PercentStandalonePriceProposalAdjuster(double percent) implements StandalonePriceProposalStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(StandalonePriceProposal item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
