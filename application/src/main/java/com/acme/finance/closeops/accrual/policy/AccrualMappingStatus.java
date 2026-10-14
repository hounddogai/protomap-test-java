package com.acme.finance.closeops.accrual.policy;

/** Where a accrual mapping is in its life cycle. */
public enum AccrualMappingStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    AccrualMappingStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
