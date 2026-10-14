package com.acme.finance.regreport.attestation.claim;

public final class DefaultAttestationScores {
    private DefaultAttestationScores() {}

    /** Starts a default attestation score in status draft. */
    public static DefaultAttestationScore newDefaultAttestationScore(String code, String title) {
        return new DefaultAttestationScore(code, title, 0.0, 0.0, 0.0, 0.0, DefaultAttestationScoreStatus.DRAFT);
    }
}
