package com.acme.finance.credit.collateral.recorditem;

/** Where a lenient collateral target is in its life cycle. */
public enum LenientCollateralTargetStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    LenientCollateralTargetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
