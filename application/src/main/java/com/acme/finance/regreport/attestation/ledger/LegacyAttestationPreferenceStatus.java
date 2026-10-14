package com.acme.finance.regreport.attestation.ledger;

/** Where a legacy attestation preference is in its life cycle. */
public enum LegacyAttestationPreferenceStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    LegacyAttestationPreferenceStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
