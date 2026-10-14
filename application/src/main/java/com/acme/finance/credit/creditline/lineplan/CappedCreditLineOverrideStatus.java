package com.acme.finance.credit.creditline.lineplan;

/** Where a capped credit line override is in its life cycle. */
public enum CappedCreditLineOverrideStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    CappedCreditLineOverrideStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
