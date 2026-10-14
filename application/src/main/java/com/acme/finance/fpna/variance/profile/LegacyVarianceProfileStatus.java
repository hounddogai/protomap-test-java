package com.acme.finance.fpna.variance.profile;

/** Where a legacy variance profile is in its life cycle. */
public enum LegacyVarianceProfileStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    LegacyVarianceProfileStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
