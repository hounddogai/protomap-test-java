package com.acme.finance.taxops.taxlot.forecast;

/** Where a scheduled tax lot checkpoint is in its life cycle. */
public enum ScheduledTaxLotCheckpointStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    ScheduledTaxLotCheckpointStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
