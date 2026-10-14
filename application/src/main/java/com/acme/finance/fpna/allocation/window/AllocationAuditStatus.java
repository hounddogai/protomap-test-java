package com.acme.finance.fpna.allocation.window;

/** Where a allocation audit is in its life cycle. */
public enum AllocationAuditStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    AllocationAuditStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
