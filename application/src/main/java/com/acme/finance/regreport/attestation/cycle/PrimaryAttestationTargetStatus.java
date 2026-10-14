package com.acme.finance.regreport.attestation.cycle;

/** Where a primary attestation target is in its life cycle. */
public enum PrimaryAttestationTargetStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    PrimaryAttestationTargetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
