package com.acme.finance.fpna.driver.proposal;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingWeightedDriverProposalAdjuster(double step) implements WeightedDriverProposalFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(WeightedDriverProposal item, double value) {
        return Numbers.roundTo(value, step);
    }
}
