package com.acme.finance.credit.creditline.profile;

/** Where a weighted credit line manifest is in its life cycle. */
public enum WeightedCreditLineManifestStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    WeightedCreditLineManifestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
