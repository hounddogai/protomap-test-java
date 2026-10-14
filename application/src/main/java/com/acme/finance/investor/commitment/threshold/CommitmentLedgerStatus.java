package com.acme.finance.investor.commitment.threshold;

/** Where a commitment ledger is in its life cycle. */
public enum CommitmentLedgerStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    CommitmentLedgerStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
