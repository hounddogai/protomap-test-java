package com.acme.finance.leasing.lease.rollup;

public record PercentPendingLeaseProposalAdjuster(double percent) implements PendingLeaseProposalAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PendingLeaseProposal item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
