package com.acme.finance.credit.covenant.audit;

/** Where a batched covenant notice is in its life cycle. */
public enum BatchedCovenantNoticeStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    BatchedCovenantNoticeStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
