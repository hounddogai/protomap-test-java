package com.acme.finance.regreport.filing.reservation;

/** Where a filing milestone is in its life cycle. */
public enum FilingMilestoneStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    FilingMilestoneStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
