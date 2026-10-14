package com.acme.finance.closeops.elimination.draft;

/** One step of the capped elimination proposal calculation. */
public interface CappedEliminationProposalModifier {
    String describe();

    double adjust(CappedEliminationProposal item, double value);
}
