package com.acme.finance.regreport.statutoryreturn.proposal;

/** Where a statutory return batch is in its life cycle. */
public enum StatutoryReturnBatchStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    StatutoryReturnBatchStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
