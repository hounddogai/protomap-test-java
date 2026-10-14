package com.acme.finance.leasing.amortization.cycle;

/** Where a weighted amortization snapshot is in its life cycle. */
public enum WeightedAmortizationSnapshotStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    WeightedAmortizationSnapshotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
