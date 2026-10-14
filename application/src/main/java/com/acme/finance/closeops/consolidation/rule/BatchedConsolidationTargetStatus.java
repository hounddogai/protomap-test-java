package com.acme.finance.closeops.consolidation.rule;

/** Where a batched consolidation target is in its life cycle. */
public enum BatchedConsolidationTargetStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    BatchedConsolidationTargetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
