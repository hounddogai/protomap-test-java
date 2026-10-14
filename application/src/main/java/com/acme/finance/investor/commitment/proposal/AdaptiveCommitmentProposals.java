package com.acme.finance.investor.commitment.proposal;

public final class AdaptiveCommitmentProposals {
    private AdaptiveCommitmentProposals() {}

    /** Starts a adaptive commitment proposal in status planned. */
    public static AdaptiveCommitmentProposal newAdaptiveCommitmentProposal(String code, String label) {
        return new AdaptiveCommitmentProposal(
                code,
                label,
                "",
                0.0,
                0,
                false,
                0.0,
                "",
                AdaptiveCommitmentProposalStatus.PLANNED);
    }
}
