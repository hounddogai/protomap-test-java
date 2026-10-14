package com.acme.finance.taxops.provision.provisionprofile;

/** Where a lenient provision bundle is in its life cycle. */
public enum LenientProvisionBundleStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    LenientProvisionBundleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
