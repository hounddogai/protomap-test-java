package com.acme.finance.regreport.statutoryreturn.score;

/** Where a legacy statutory return score is in its life cycle. */
public enum LegacyStatutoryReturnScoreStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    LegacyStatutoryReturnScoreStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
