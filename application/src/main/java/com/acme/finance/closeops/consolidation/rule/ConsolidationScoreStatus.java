package com.acme.finance.closeops.consolidation.rule;

/** Where a consolidation score is in its life cycle. */
public enum ConsolidationScoreStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    ConsolidationScoreStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
