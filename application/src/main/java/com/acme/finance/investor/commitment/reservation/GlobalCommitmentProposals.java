package com.acme.finance.investor.commitment.reservation;

public final class GlobalCommitmentProposals {
    private GlobalCommitmentProposals() {}

    /** Starts a global commitment proposal in status planned. */
    public static GlobalCommitmentProposal newGlobalCommitmentProposal(String code, String title) {
        return new GlobalCommitmentProposal(
                code,
                title,
                "",
                "",
                0,
                0.0,
                0,
                0.0,
                0,
                GlobalCommitmentProposalStatus.PLANNED);
    }
}
