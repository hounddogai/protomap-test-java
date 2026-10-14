package com.acme.finance.taxops.nexus.metric;

/** Where a pending nexus quota is in its life cycle. */
public enum PendingNexusQuotaStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    PendingNexusQuotaStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
