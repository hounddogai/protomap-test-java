package com.acme.finance.regreport.attestation.attestationthreshold;

public final class AttestationOverrides {
    private AttestationOverrides() {}

    /** Starts a attestation override in status new. */
    public static AttestationOverride newAttestationOverride(String code, String label) {
        return new AttestationOverride(code, label, 0, 0, 0, "", 0.0, "", 0, 0, 0, AttestationOverrideStatus.NEW);
    }
}
