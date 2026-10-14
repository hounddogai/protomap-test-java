package com.acme.finance.regreport.attestation.group;

/** Where a scheduled attestation baseline is in its life cycle. */
public enum ScheduledAttestationBaselineStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    ScheduledAttestationBaselineStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
