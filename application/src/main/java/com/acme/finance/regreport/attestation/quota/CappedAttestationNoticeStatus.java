package com.acme.finance.regreport.attestation.quota;

/** Where a capped attestation notice is in its life cycle. */
public enum CappedAttestationNoticeStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    CappedAttestationNoticeStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
