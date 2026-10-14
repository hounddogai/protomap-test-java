package com.acme.finance.credit.covenant.allocation;

/** Where a covenant allocation is in its life cycle. */
public enum CovenantAllocationStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    CovenantAllocationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
