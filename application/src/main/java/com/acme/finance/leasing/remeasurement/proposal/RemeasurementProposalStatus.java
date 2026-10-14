package com.acme.finance.leasing.remeasurement.proposal;

/** Where a remeasurement proposal is in its life cycle. */
public enum RemeasurementProposalStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    RemeasurementProposalStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
