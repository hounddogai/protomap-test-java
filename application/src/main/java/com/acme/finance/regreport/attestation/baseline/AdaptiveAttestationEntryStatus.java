package com.acme.finance.regreport.attestation.baseline;

/** Where a adaptive attestation entry is in its life cycle. */
public enum AdaptiveAttestationEntryStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    AdaptiveAttestationEntryStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
