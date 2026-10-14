package com.acme.finance.revrec.standaloneprice.estimate;

public record MinimumDefaultStandalonePriceProposalAdjuster(
        double minimum) implements DefaultStandalonePriceProposalAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(DefaultStandalonePriceProposal item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
