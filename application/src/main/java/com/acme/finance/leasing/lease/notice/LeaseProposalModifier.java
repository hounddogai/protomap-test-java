package com.acme.finance.leasing.lease.notice;

/** One step of the lease proposal calculation. */
public interface LeaseProposalModifier {
    String describe();

    double adjust(LeaseProposal item, double value);
}
