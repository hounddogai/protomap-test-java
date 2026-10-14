package com.acme.finance.taxops.nexus.proposal;

import java.util.HashMap;

public final class NexusProposals {
    private NexusProposals() {}

    /** Starts a nexus proposal in status planned. */
    public static NexusProposal newNexusProposal(String code, String title) {
        return new NexusProposal(code, title, "", "", 0, 0, new HashMap<>(), 0, 0, NexusProposalStatus.PLANNED);
    }
}
