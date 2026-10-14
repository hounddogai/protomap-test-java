package com.acme.finance.revrec.schedule.pendingschedulebatch;

/** Where a seasonal schedule batch is in its life cycle. */
public enum SeasonalScheduleBatchStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    SeasonalScheduleBatchStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
