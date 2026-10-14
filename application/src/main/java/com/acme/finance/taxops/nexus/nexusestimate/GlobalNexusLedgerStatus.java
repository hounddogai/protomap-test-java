package com.acme.finance.taxops.nexus.nexusestimate;

/** Where a global nexus ledger is in its life cycle. */
public enum GlobalNexusLedgerStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    GlobalNexusLedgerStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
