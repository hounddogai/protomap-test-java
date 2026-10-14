package com.acme.finance.fpna.allocation.slot;

import java.util.ArrayList;

public final class AllocationProposals {
    private AllocationProposals() {}

    /** Starts a allocation proposal in status requested. */
    public static AllocationProposal newAllocationProposal(String code, String name) {
        return new AllocationProposal(
                code,
                name,
                "",
                false,
                0,
                new ArrayList<>(),
                "",
                0.0,
                "",
                0.0,
                "",
                AllocationProposalStatus.REQUESTED);
    }
}
