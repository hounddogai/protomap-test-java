package com.acme.finance.regreport.attestation.attestationthreshold;

public final class CappedAttestationThresholds {
    private CappedAttestationThresholds() {}

    /** Starts a capped attestation threshold in status open. */
    public static CappedAttestationThreshold newCappedAttestationThreshold(String code, String title) {
        return new CappedAttestationThreshold(
                code,
                title,
                0,
                "",
                0.0,
                "",
                false,
                0,
                "",
                "",
                "",
                CappedAttestationThresholdStatus.OPEN);
    }
}
