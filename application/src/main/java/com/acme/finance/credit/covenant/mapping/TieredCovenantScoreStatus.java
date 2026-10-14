package com.acme.finance.credit.covenant.mapping;

/** Where a tiered covenant score is in its life cycle. */
public enum TieredCovenantScoreStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    TieredCovenantScoreStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
