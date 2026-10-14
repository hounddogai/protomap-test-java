package com.acme.finance.fpna.driver.milestone;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingBatchedDriverProposalAdjuster(double step) implements BatchedDriverProposalAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(BatchedDriverProposal item, double value) {
        return Numbers.roundTo(value, step);
    }
}
