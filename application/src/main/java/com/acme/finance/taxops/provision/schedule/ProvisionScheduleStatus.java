package com.acme.finance.taxops.provision.schedule;

/** Where a provision schedule is in its life cycle. */
public enum ProvisionScheduleStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    ProvisionScheduleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
