package com.acme.finance.leasing.renewal.proposal;

/** One step of the batched renewal proposal calculation. */
public interface BatchedRenewalProposalAdjuster {
    String describe();

    double adjust(BatchedRenewalProposal item, double value);
}
