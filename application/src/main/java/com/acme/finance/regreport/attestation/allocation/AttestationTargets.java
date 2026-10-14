package com.acme.finance.regreport.attestation.allocation;

public final class AttestationTargets {
    private AttestationTargets() {}

    /** Starts a attestation target in status new. */
    public static AttestationTarget newAttestationTarget(String code, String title) {
        return new AttestationTarget(code, title, 0.0, 0.0, "", AttestationTargetStatus.NEW);
    }
}
