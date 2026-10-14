package com.acme.finance.investor.commitment.score;

/** Where a adaptive commitment ledger is in its life cycle. */
public enum AdaptiveCommitmentLedgerStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    AdaptiveCommitmentLedgerStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
