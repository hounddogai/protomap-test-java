package com.acme.finance.regreport.attestation.attestationmetric;

public final class AttestationBatches {
    private AttestationBatches() {}

    /** Starts a attestation batch in status proposed. */
    public static AttestationBatch newAttestationBatch(String code, String name) {
        return new AttestationBatch(code, name, 0, "", 0.0, "", "", 0.0, false, "", 0, AttestationBatchStatus.PROPOSED);
    }
}
