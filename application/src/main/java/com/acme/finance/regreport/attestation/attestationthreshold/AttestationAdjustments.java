package com.acme.finance.regreport.attestation.attestationthreshold;

public final class AttestationAdjustments {
    private AttestationAdjustments() {}

    /** Starts a attestation adjustment in status idle. */
    public static AttestationAdjustment newAttestationAdjustment(String code, String label) {
        return new AttestationAdjustment(code, label, "", "", 0.0, "", 0.0, "", AttestationAdjustmentStatus.IDLE);
    }
}
