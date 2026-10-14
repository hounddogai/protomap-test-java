package com.acme.finance.leasing.lease.rollup;

/** One step of the pending lease proposal calculation. */
public interface PendingLeaseProposalAdjuster {
    String describe();

    double adjust(PendingLeaseProposal item, double value);
}
