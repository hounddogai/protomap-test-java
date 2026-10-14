package com.acme.finance.fpna.allocation.request;

/** One step of the pending allocation proposal calculation. */
public interface PendingAllocationProposalAdjuster {
    String describe();

    double adjust(PendingAllocationProposal item, double value);
}
