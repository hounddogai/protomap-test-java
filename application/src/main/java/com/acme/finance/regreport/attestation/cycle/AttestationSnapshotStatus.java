package com.acme.finance.regreport.attestation.cycle;

/** Where a attestation snapshot is in its life cycle. */
public enum AttestationSnapshotStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    AttestationSnapshotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
