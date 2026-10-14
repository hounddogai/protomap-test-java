package com.acme.finance.leasing.lease.leaseplan;

/** Where a scheduled lease schedule is in its life cycle. */
public enum ScheduledLeaseScheduleStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    ScheduledLeaseScheduleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
