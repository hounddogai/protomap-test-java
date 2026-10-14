package com.acme.finance.leasing.renewal.renewalproposal;

/** Where a scheduled renewal rollup is in its life cycle. */
public enum ScheduledRenewalRollupStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    ScheduledRenewalRollupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
