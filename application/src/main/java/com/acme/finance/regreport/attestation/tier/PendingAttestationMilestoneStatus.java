package com.acme.finance.regreport.attestation.tier;

/** Where a pending attestation milestone is in its life cycle. */
public enum PendingAttestationMilestoneStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    PendingAttestationMilestoneStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
