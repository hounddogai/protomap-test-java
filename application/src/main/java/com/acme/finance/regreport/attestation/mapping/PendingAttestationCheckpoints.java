package com.acme.finance.regreport.attestation.mapping;

public final class PendingAttestationCheckpoints {
    private PendingAttestationCheckpoints() {}

    /** Starts a pending attestation checkpoint in status new. */
    public static PendingAttestationCheckpoint newPendingAttestationCheckpoint(String code, String label) {
        return new PendingAttestationCheckpoint(code, label, "", "", 0.0, 0, PendingAttestationCheckpointStatus.NEW);
    }
}
