package com.acme.finance.leasing.renewal.renewalproposal;

/** One step of the global renewal proposal calculation. */
public interface GlobalRenewalProposalAdjuster {
    String describe();

    double adjust(GlobalRenewalProposal item, double value);
}
