package com.acme.finance.leasing.rightofuse.request;

/** Where a legacy right of use draft is in its life cycle. */
public enum LegacyRightOfUseDraftStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    LegacyRightOfUseDraftStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
