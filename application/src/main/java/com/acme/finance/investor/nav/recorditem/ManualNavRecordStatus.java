package com.acme.finance.investor.nav.recorditem;

/** Where a manual nav record is in its life cycle. */
public enum ManualNavRecordStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    ManualNavRecordStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
