package com.acme.finance.closeops.consolidation.consolidationtarget;

/** Where a strict consolidation target is in its life cycle. */
public enum StrictConsolidationTargetStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    StrictConsolidationTargetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
