package com.acme.finance.investor.distribution.proposal;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPrimaryDistributionProposalAdjuster(double step) implements PrimaryDistributionProposalModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PrimaryDistributionProposal item, double value) {
        return Numbers.roundTo(value, step);
    }
}
