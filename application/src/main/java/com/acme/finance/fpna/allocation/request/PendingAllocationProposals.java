package com.acme.finance.fpna.allocation.request;

public final class PendingAllocationProposals {
    private PendingAllocationProposals() {}

    /** Starts a pending allocation proposal in status created. */
    public static PendingAllocationProposal newPendingAllocationProposal(String code, String title) {
        return new PendingAllocationProposal(code, title, "", 0.0, "", "", PendingAllocationProposalStatus.CREATED);
    }
}
