package com.acme.finance.closeops.periodclose.closewindow;

/** Where a global period close mapping is in its life cycle. */
public enum GlobalPeriodCloseMappingStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    GlobalPeriodCloseMappingStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
