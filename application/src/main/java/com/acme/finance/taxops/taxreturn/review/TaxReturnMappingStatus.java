package com.acme.finance.taxops.taxreturn.review;

/** Where a tax return mapping is in its life cycle. */
public enum TaxReturnMappingStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    TaxReturnMappingStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
