package com.acme.finance.taxops.withholding.withholdingreview;

/** Where a withholding cycle is in its life cycle. */
public enum WithholdingCycleStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    WithholdingCycleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
