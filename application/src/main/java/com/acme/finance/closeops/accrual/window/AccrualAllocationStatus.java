package com.acme.finance.closeops.accrual.window;

/** Where a accrual allocation is in its life cycle. */
public enum AccrualAllocationStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    AccrualAllocationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
