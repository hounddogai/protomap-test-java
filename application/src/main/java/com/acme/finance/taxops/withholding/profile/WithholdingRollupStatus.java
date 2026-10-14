package com.acme.finance.taxops.withholding.profile;

/** Where a withholding rollup is in its life cycle. */
public enum WithholdingRollupStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    WithholdingRollupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
