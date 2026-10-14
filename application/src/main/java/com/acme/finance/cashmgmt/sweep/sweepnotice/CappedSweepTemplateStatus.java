package com.acme.finance.cashmgmt.sweep.sweepnotice;

/** Where a capped sweep template is in its life cycle. */
public enum CappedSweepTemplateStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    CappedSweepTemplateStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
