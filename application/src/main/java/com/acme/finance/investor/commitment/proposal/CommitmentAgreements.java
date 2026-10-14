package com.acme.finance.investor.commitment.proposal;

public final class CommitmentAgreements {
    private CommitmentAgreements() {}

    /** Starts a commitment agreement in status idle. */
    public static CommitmentAgreement newCommitmentAgreement(String code, String label) {
        return new CommitmentAgreement(code, label, "", "", "", 0.0, "", 0, CommitmentAgreementStatus.IDLE);
    }
}
