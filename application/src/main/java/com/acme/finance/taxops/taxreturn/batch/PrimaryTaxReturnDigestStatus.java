package com.acme.finance.taxops.taxreturn.batch;

/** Where a primary tax return digest is in its life cycle. */
public enum PrimaryTaxReturnDigestStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    PrimaryTaxReturnDigestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
