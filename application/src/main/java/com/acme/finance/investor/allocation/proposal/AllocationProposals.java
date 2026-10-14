package com.acme.finance.investor.allocation.proposal;

public final class AllocationProposals {
    private AllocationProposals() {}

    /** Starts a allocation proposal in status idle. */
    public static AllocationProposal newAllocationProposal(String code, String name) {
        return new AllocationProposal(code, name, "", 0.0, 0, false, "", AllocationProposalStatus.IDLE);
    }
}
