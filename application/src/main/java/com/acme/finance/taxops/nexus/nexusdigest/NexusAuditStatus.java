package com.acme.finance.taxops.nexus.nexusdigest;

/** Where a nexus audit is in its life cycle. */
public enum NexusAuditStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    NexusAuditStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
