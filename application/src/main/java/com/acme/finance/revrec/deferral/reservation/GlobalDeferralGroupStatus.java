package com.acme.finance.revrec.deferral.reservation;

/** Where a global deferral group is in its life cycle. */
public enum GlobalDeferralGroupStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    GlobalDeferralGroupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
