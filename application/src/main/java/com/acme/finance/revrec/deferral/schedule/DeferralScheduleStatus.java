package com.acme.finance.revrec.deferral.schedule;

/** Where a deferral schedule is in its life cycle. */
public enum DeferralScheduleStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    DeferralScheduleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
