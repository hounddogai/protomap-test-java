package com.acme.finance.regreport.attestation.metric;

public final class AttestationScores {
    private AttestationScores() {}

    /** Starts a attestation score in status open. */
    public static AttestationScore newAttestationScore(String code, String title) {
        return new AttestationScore(code, title, 0, 0.0, 0.0, 0, "", "", "", AttestationScoreStatus.OPEN);
    }
}
