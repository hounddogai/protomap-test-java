package com.acme.finance.closeops.elimination.quota;

/** Where a elimination quota is in its life cycle. */
public enum EliminationQuotaStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    EliminationQuotaStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
