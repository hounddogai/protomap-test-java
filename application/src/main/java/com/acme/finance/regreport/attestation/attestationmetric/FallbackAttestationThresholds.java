package com.acme.finance.regreport.attestation.attestationmetric;

public final class FallbackAttestationThresholds {
    private FallbackAttestationThresholds() {}

    /** Starts a fallback attestation threshold in status requested. */
    public static FallbackAttestationThreshold newFallbackAttestationThreshold(String code, String title) {
        return new FallbackAttestationThreshold(
                code,
                title,
                "",
                0.0,
                0,
                "",
                "",
                0,
                0,
                FallbackAttestationThresholdStatus.REQUESTED);
    }
}
