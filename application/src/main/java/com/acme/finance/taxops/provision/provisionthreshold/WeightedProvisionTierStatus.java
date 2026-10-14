package com.acme.finance.taxops.provision.provisionthreshold;

/** Where a weighted provision tier is in its life cycle. */
public enum WeightedProvisionTierStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    WeightedProvisionTierStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
