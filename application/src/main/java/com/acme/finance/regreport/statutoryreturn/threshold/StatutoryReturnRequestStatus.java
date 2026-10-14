package com.acme.finance.regreport.statutoryreturn.threshold;

/** Where a statutory return request is in its life cycle. */
public enum StatutoryReturnRequestStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    StatutoryReturnRequestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
