package com.acme.finance.credit.covenant.threshold;

/** Where a legacy covenant score is in its life cycle. */
public enum LegacyCovenantScoreStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    LegacyCovenantScoreStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
