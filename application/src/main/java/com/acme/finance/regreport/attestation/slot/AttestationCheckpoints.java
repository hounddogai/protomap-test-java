package com.acme.finance.regreport.attestation.slot;

public final class AttestationCheckpoints {
    private AttestationCheckpoints() {}

    /** Starts a attestation checkpoint in status new. */
    public static AttestationCheckpoint newAttestationCheckpoint(String code, String label) {
        return new AttestationCheckpoint(code, label, "", "", 0, "", "", 0, AttestationCheckpointStatus.NEW);
    }
}
