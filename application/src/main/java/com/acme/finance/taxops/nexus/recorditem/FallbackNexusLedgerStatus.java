package com.acme.finance.taxops.nexus.recorditem;

/** Where a fallback nexus ledger is in its life cycle. */
public enum FallbackNexusLedgerStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    FallbackNexusLedgerStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
