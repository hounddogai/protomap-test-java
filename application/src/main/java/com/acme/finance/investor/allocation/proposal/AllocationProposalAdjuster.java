package com.acme.finance.investor.allocation.proposal;

/** One step of the allocation proposal calculation. */
public interface AllocationProposalAdjuster {
    String describe();

    double adjust(AllocationProposal item, double value);
}
