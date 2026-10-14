package com.acme.finance.taxops.withholding.withholdingbundle;

/** Where a withholding digest is in its life cycle. */
public enum WithholdingDigestStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    WithholdingDigestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
