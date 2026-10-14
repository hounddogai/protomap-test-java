package com.acme.finance.regreport.attestation.schedule;

/** Where a attestation schedule is in its life cycle. */
public enum AttestationScheduleStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    AttestationScheduleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
