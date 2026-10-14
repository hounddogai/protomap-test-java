package com.acme.finance.closeops.accrual.manifest;

/** Where a accrual entry is in its life cycle. */
public enum AccrualEntryStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    AccrualEntryStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
