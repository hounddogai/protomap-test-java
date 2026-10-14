package com.acme.finance.regreport.attestation.baseline;

public final class StrictAttestationBaselines {
    private StrictAttestationBaselines() {}

    /** Starts a strict attestation baseline in status idle. */
    public static StrictAttestationBaseline newStrictAttestationBaseline(String code, String label) {
        return new StrictAttestationBaseline(
                code,
                label,
                0.0,
                0.0,
                "",
                "",
                0,
                0.0,
                0,
                StrictAttestationBaselineStatus.IDLE);
    }
}
