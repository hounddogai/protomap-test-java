package com.acme.finance.leasing.lease.rollup;

public record MinimumPendingLeaseProposalAdjuster(double minimum) implements PendingLeaseProposalAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PendingLeaseProposal item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
