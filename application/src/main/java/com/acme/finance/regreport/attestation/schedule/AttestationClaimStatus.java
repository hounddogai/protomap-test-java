package com.acme.finance.regreport.attestation.schedule;

/** Where a attestation claim is in its life cycle. */
public enum AttestationClaimStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    AttestationClaimStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
