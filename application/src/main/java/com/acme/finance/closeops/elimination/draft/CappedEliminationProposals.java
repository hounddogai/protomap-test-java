package com.acme.finance.closeops.elimination.draft;

public final class CappedEliminationProposals {
    private CappedEliminationProposals() {}

    /** Starts a capped elimination proposal in status planned. */
    public static CappedEliminationProposal newCappedEliminationProposal(String code, String name) {
        return new CappedEliminationProposal(code, name, 0.0, 0, 0, 0.0, "", CappedEliminationProposalStatus.PLANNED);
    }
}
