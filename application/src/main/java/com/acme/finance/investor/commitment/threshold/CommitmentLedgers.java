package com.acme.finance.investor.commitment.threshold;

import java.util.ArrayList;

public final class CommitmentLedgers {
    private CommitmentLedgers() {}

    /** Starts a commitment ledger in status proposed. */
    public static CommitmentLedger newCommitmentLedger(String code, String title) {
        return new CommitmentLedger(code, title, "", 0, new ArrayList<>(), 0.0, CommitmentLedgerStatus.PROPOSED);
    }
}
