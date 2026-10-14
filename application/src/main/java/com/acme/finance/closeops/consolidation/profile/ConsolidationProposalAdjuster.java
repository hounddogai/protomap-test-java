package com.acme.finance.closeops.consolidation.profile;

/** One step of the consolidation proposal calculation. */
public interface ConsolidationProposalAdjuster {
    String describe();

    double adjust(ConsolidationProposal item, double value);
}
