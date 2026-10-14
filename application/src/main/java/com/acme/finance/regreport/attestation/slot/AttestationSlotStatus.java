package com.acme.finance.regreport.attestation.slot;

/** Where a attestation slot is in its life cycle. */
public enum AttestationSlotStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    AttestationSlotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
