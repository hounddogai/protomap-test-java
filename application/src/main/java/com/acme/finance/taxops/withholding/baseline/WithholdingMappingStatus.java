package com.acme.finance.taxops.withholding.baseline;

/** Where a withholding mapping is in its life cycle. */
public enum WithholdingMappingStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    WithholdingMappingStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
