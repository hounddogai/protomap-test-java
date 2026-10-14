package com.acme.finance.revrec.deferral.overrideitem;

/** Where a capped deferral record is in its life cycle. */
public enum CappedDeferralRecordStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    CappedDeferralRecordStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
