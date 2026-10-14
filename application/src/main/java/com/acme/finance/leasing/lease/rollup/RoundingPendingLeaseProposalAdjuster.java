package com.acme.finance.leasing.lease.rollup;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPendingLeaseProposalAdjuster(double step) implements PendingLeaseProposalAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PendingLeaseProposal item, double value) {
        return Numbers.roundTo(value, step);
    }
}
