package com.acme.finance.taxops.withholding.checkpoint;

/** Where a withholding score is in its life cycle. */
public enum WithholdingScoreStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    WithholdingScoreStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
