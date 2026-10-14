package com.acme.finance.investor.commitment.recorditem;

/** One step of the commitment proposal calculation. */
public interface CommitmentProposalModifier {
    String describe();

    double adjust(CommitmentProposal item, double value);
}
