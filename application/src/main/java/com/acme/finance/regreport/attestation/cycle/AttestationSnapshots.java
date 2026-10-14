package com.acme.finance.regreport.attestation.cycle;

public final class AttestationSnapshots {
    private AttestationSnapshots() {}

    /** Starts a attestation snapshot in status draft. */
    public static AttestationSnapshot newAttestationSnapshot(String code, String name) {
        return new AttestationSnapshot(code, name, "", 0.0, 0.0, 0, "", AttestationSnapshotStatus.DRAFT);
    }
}
