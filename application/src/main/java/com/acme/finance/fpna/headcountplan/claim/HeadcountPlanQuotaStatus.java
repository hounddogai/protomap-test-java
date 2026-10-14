package com.acme.finance.fpna.headcountplan.claim;

/** Where a headcount plan quota is in its life cycle. */
public enum HeadcountPlanQuotaStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    HeadcountPlanQuotaStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
