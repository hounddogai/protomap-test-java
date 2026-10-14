package com.acme.finance.leasing.lease.leasethreshold;

/** Where a lenient lease plan is in its life cycle. */
public enum LenientLeasePlanStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    LenientLeasePlanStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
