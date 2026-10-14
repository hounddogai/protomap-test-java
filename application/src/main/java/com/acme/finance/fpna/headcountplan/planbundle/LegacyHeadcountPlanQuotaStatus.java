package com.acme.finance.fpna.headcountplan.planbundle;

/** Where a legacy headcount plan quota is in its life cycle. */
public enum LegacyHeadcountPlanQuotaStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    LegacyHeadcountPlanQuotaStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
