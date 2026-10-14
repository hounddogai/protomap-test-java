package com.acme.finance.leasing.rightofuse.digest;

/** Where a right of use digest is in its life cycle. */
public enum RightOfUseDigestStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    RightOfUseDigestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
