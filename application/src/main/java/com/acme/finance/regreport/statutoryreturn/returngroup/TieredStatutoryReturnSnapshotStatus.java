package com.acme.finance.regreport.statutoryreturn.returngroup;

/** Where a tiered statutory return snapshot is in its life cycle. */
public enum TieredStatutoryReturnSnapshotStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    TieredStatutoryReturnSnapshotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
