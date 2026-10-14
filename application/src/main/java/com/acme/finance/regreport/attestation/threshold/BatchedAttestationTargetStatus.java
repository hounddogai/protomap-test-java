package com.acme.finance.regreport.attestation.threshold;

/** Where a batched attestation target is in its life cycle. */
public enum BatchedAttestationTargetStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    BatchedAttestationTargetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
