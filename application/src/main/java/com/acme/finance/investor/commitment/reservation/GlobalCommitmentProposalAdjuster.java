package com.acme.finance.investor.commitment.reservation;

/** One step of the global commitment proposal calculation. */
public interface GlobalCommitmentProposalAdjuster {
    String describe();

    double adjust(GlobalCommitmentProposal item, double value);
}
