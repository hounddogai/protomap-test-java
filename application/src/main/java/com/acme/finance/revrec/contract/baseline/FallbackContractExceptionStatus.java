package com.acme.finance.revrec.contract.baseline;

/** Where a fallback contract exception is in its life cycle. */
public enum FallbackContractExceptionStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    FallbackContractExceptionStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
