package com.acme.finance.closeops.periodclose.closewindow;

/** Where a adaptive period close window is in its life cycle. */
public enum AdaptivePeriodCloseWindowStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    AdaptivePeriodCloseWindowStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
