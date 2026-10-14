package com.acme.finance.fpna.allocation.bundle;

/** Where a legacy allocation digest is in its life cycle. */
public enum LegacyAllocationDigestStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    LegacyAllocationDigestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
