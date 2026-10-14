package com.acme.finance.revrec.deferral.window;

/** Where a deferral record is in its life cycle. */
public enum DeferralRecordStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    DeferralRecordStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
