package com.acme.finance.taxops.taxreturn.metric;

/** Where a tax return batch is in its life cycle. */
public enum TaxReturnBatchStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    TaxReturnBatchStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
