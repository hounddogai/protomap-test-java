package com.acme.finance.revrec.contract.baseline;

/** Where a adaptive contract segment is in its life cycle. */
public enum AdaptiveContractSegmentStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    AdaptiveContractSegmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
