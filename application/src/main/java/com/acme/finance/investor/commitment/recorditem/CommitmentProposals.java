package com.acme.finance.investor.commitment.recorditem;

public final class CommitmentProposals {
    private CommitmentProposals() {}

    /** Starts a commitment proposal in status requested. */
    public static CommitmentProposal newCommitmentProposal(String code, String title) {
        return new CommitmentProposal(code, title, 0, 0, 0, 0, "", "", 0.0, 0.0, CommitmentProposalStatus.REQUESTED);
    }
}
