package com.acme.finance.investor.commitment.audit;

import java.util.ArrayList;

public final class CommitmentClaims {
    private CommitmentClaims() {}

    /** Starts a commitment claim in status requested. */
    public static CommitmentClaim newCommitmentClaim(String code, String title) {
        return new CommitmentClaim(code, title, 0.0, 0.0, 0, new ArrayList<>(), "", 0, CommitmentClaimStatus.REQUESTED);
    }
}
