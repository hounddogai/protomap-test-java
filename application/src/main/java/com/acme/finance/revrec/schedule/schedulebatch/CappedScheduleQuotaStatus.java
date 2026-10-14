package com.acme.finance.revrec.schedule.schedulebatch;

/** Where a capped schedule quota is in its life cycle. */
public enum CappedScheduleQuotaStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    CappedScheduleQuotaStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
