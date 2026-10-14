package com.acme.finance.taxops.withholding.claim;

/** Where a manual withholding digest is in its life cycle. */
public enum ManualWithholdingDigestStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    ManualWithholdingDigestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
