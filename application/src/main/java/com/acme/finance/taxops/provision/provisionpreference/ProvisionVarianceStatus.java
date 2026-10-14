package com.acme.finance.taxops.provision.provisionpreference;

/** Where a provision variance is in its life cycle. */
public enum ProvisionVarianceStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    ProvisionVarianceStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
