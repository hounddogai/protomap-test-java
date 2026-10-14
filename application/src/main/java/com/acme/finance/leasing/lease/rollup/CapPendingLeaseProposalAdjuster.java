package com.acme.finance.leasing.lease.rollup;

public record CapPendingLeaseProposalAdjuster(double cap) implements PendingLeaseProposalAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PendingLeaseProposal item, double value) {
        return Math.min(value, cap);
    }
}
