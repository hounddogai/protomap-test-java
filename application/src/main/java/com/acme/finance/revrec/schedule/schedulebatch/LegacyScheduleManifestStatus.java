package com.acme.finance.revrec.schedule.schedulebatch;

/** Where a legacy schedule manifest is in its life cycle. */
public enum LegacyScheduleManifestStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    LegacyScheduleManifestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
