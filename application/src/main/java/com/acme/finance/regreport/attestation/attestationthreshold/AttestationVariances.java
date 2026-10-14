package com.acme.finance.regreport.attestation.attestationthreshold;

public final class AttestationVariances {
    private AttestationVariances() {}

    /** Starts a attestation variance in status draft. */
    public static AttestationVariance newAttestationVariance(String code, String name) {
        return new AttestationVariance(code, name, "", false, "", 0, AttestationVarianceStatus.DRAFT);
    }
}
