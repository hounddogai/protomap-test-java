package com.acme.finance.investor.distribution.distributionsnapshot;

/** Where a lenient distribution manifest is in its life cycle. */
public enum LenientDistributionManifestStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    LenientDistributionManifestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
