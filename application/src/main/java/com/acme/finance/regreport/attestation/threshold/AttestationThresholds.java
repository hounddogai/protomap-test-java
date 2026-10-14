package com.acme.finance.regreport.attestation.threshold;

public final class AttestationThresholds {
    private AttestationThresholds() {}

    /** Starts a attestation threshold in status open. */
    public static AttestationThreshold newAttestationThreshold(String code, String title) {
        return new AttestationThreshold(
                code,
                title,
                0,
                false,
                0.0,
                0,
                0.0,
                "",
                "",
                "",
                0.0,
                AttestationThresholdStatus.OPEN);
    }
}
