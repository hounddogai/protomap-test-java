package com.acme.finance.fpna.variance.bundle;

/** Where a variance bundle is in its life cycle. */
public enum VarianceBundleStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    VarianceBundleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
