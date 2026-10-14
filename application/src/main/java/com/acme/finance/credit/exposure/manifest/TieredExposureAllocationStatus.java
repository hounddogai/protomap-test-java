package com.acme.finance.credit.exposure.manifest;

/** Where a tiered exposure allocation is in its life cycle. */
public enum TieredExposureAllocationStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    TieredExposureAllocationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
