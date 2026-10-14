package com.acme.finance.fpna.variance.variancebundle;

/** Where a pending variance cycle is in its life cycle. */
public enum PendingVarianceCycleStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    PendingVarianceCycleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
