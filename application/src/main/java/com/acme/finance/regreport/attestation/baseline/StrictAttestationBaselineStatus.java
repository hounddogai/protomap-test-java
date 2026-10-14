package com.acme.finance.regreport.attestation.baseline;

/** Where a strict attestation baseline is in its life cycle. */
public enum StrictAttestationBaselineStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    StrictAttestationBaselineStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
