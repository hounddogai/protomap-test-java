package com.acme.finance.investor.distribution.profile;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCappedDistributionProposalAdjuster(double step) implements CappedDistributionProposalAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CappedDistributionProposal item, double value) {
        return Numbers.roundTo(value, step);
    }
}
