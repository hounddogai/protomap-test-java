package com.acme.finance.closeops.consolidation.consolidationrule;

/** Where a primary consolidation draft is in its life cycle. */
public enum PrimaryConsolidationDraftStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    PrimaryConsolidationDraftStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
