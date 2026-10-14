package com.acme.finance.revrec.deferral.proposal;

/** Where a deferral group is in its life cycle. */
public enum DeferralGroupStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    DeferralGroupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
