package com.acme.finance.fpna.allocation.slot;

/** One step of the allocation proposal calculation. */
public interface AllocationProposalModifier {
    String describe();

    double adjust(AllocationProposal item, double value);
}
