package com.acme.finance.closeops.elimination.quota;

import java.util.ArrayList;
import java.util.HashMap;

public final class EliminationProposals {
    private EliminationProposals() {}

    /** Starts a elimination proposal in status planned. */
    public static EliminationProposal newEliminationProposal(String code, String name) {
        return new EliminationProposal(
                code,
                name,
                "",
                0,
                "",
                "",
                new HashMap<>(),
                new ArrayList<>(),
                0,
                EliminationProposalStatus.PLANNED);
    }
}
