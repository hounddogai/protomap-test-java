package com.acme.finance.leasing.renewal.tier;

/** Where a renewal batch is in its life cycle. */
public enum RenewalBatchStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    RenewalBatchStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
