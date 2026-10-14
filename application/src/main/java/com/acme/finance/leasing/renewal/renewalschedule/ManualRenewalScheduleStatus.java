package com.acme.finance.leasing.renewal.renewalschedule;

/** Where a manual renewal schedule is in its life cycle. */
public enum ManualRenewalScheduleStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    ManualRenewalScheduleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
