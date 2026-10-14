package com.acme.finance.regreport.filing.profile;

/** Where a manual filing tier is in its life cycle. */
public enum ManualFilingTierStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    ManualFilingTierStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
