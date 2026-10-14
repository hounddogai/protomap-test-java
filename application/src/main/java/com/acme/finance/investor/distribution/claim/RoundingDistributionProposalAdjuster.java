package com.acme.finance.investor.distribution.claim;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingDistributionProposalAdjuster(double step) implements DistributionProposalModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(DistributionProposal item, double value) {
        return Numbers.roundTo(value, step);
    }
}
