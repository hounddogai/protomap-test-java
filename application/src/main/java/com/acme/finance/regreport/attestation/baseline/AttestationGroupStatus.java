package com.acme.finance.regreport.attestation.baseline;

/** Where a attestation group is in its life cycle. */
public enum AttestationGroupStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    AttestationGroupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
