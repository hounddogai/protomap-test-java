package com.acme.finance.credit.exposure.defaultexposurebundle;

/** Where a exposure checkpoint is in its life cycle. */
public enum ExposureCheckpointStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    ExposureCheckpointStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
