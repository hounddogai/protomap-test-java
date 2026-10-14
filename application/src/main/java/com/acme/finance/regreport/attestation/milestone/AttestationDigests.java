package com.acme.finance.regreport.attestation.milestone;

public final class AttestationDigests {
    private AttestationDigests() {}

    /** Starts a attestation digest in status requested. */
    public static AttestationDigest newAttestationDigest(String code, String title) {
        return new AttestationDigest(code, title, "", 0.0, 0, AttestationDigestStatus.REQUESTED);
    }
}
