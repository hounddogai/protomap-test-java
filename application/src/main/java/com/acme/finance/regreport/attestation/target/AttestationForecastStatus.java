package com.acme.finance.regreport.attestation.target;

/** Where a attestation forecast is in its life cycle. */
public enum AttestationForecastStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    AttestationForecastStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
