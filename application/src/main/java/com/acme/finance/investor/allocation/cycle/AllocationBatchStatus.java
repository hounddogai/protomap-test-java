package com.acme.finance.investor.allocation.cycle;

/** Where a allocation batch is in its life cycle. */
public enum AllocationBatchStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    AllocationBatchStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
