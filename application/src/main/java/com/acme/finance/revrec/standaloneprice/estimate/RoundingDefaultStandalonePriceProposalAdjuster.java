package com.acme.finance.revrec.standaloneprice.estimate;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingDefaultStandalonePriceProposalAdjuster(
        double step) implements DefaultStandalonePriceProposalAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(DefaultStandalonePriceProposal item, double value) {
        return Numbers.roundTo(value, step);
    }
}
