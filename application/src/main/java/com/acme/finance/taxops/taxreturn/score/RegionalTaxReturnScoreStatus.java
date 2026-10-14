package com.acme.finance.taxops.taxreturn.score;

/** Where a regional tax return score is in its life cycle. */
public enum RegionalTaxReturnScoreStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    RegionalTaxReturnScoreStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
