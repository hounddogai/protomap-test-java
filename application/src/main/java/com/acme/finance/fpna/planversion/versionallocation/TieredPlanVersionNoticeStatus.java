package com.acme.finance.fpna.planversion.versionallocation;

/** Where a tiered plan version notice is in its life cycle. */
public enum TieredPlanVersionNoticeStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    TieredPlanVersionNoticeStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
