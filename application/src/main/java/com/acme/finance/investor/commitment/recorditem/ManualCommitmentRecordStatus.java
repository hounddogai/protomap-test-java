package com.acme.finance.investor.commitment.recorditem;

/** Where a manual commitment record is in its life cycle. */
public enum ManualCommitmentRecordStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    ManualCommitmentRecordStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
