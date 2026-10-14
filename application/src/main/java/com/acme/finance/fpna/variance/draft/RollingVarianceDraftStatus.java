package com.acme.finance.fpna.variance.draft;

/** Where a rolling variance draft is in its life cycle. */
public enum RollingVarianceDraftStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    RollingVarianceDraftStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
