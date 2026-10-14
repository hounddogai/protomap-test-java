package com.acme.finance.investor.commitment.score;

public final class AdaptiveCommitmentLedgers {
    private AdaptiveCommitmentLedgers() {}

    /** Starts a adaptive commitment ledger in status proposed. */
    public static AdaptiveCommitmentLedger newAdaptiveCommitmentLedger(String code, String label) {
        return new AdaptiveCommitmentLedger(
                code,
                label,
                0,
                "",
                "",
                0.0,
                false,
                "",
                "",
                false,
                AdaptiveCommitmentLedgerStatus.PROPOSED);
    }
}
