package com.acme.finance.leasing.lease.notice;

public record CapLeaseProposalAdjuster(double cap) implements LeaseProposalModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LeaseProposal item, double value) {
        return Math.min(value, cap);
    }
}
