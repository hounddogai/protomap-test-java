package com.acme.finance.leasing.renewal.proposal;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingBatchedRenewalProposalAdjuster(double step) implements BatchedRenewalProposalAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(BatchedRenewalProposal item, double value) {
        return Numbers.roundTo(value, step);
    }
}
