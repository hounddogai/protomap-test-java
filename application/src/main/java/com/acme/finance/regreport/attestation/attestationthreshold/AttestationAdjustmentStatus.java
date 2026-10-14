package com.acme.finance.regreport.attestation.attestationthreshold;

/** Where a attestation adjustment is in its life cycle. */
public enum AttestationAdjustmentStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    AttestationAdjustmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
