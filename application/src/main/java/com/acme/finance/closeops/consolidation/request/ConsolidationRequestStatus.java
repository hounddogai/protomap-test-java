package com.acme.finance.closeops.consolidation.request;

/** Where a consolidation request is in its life cycle. */
public enum ConsolidationRequestStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    ConsolidationRequestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
