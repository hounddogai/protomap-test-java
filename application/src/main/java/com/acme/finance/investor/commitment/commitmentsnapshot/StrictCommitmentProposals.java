package com.acme.finance.investor.commitment.commitmentsnapshot;

import java.util.HashMap;

public final class StrictCommitmentProposals {
    private StrictCommitmentProposals() {}

    /** Starts a strict commitment proposal in status draft. */
    public static StrictCommitmentProposal newStrictCommitmentProposal(String code, String label) {
        return new StrictCommitmentProposal(
                code,
                label,
                "",
                new HashMap<>(),
                "",
                0.0,
                StrictCommitmentProposalStatus.DRAFT);
    }
}
