package com.acme.finance.closeops.consolidation.rule;

/** Where a fallback consolidation target is in its life cycle. */
public enum FallbackConsolidationTargetStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    FallbackConsolidationTargetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
