package com.acme.finance.closeops.elimination.window;

/** Where a elimination slot is in its life cycle. */
public enum EliminationSlotStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    EliminationSlotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
