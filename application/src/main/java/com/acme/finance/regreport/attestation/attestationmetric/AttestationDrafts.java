package com.acme.finance.regreport.attestation.attestationmetric;

public final class AttestationDrafts {
    private AttestationDrafts() {}

    /** Starts a attestation draft in status requested. */
    public static AttestationDraft newAttestationDraft(String code, String name) {
        return new AttestationDraft(code, name, 0, "", "", "", 0, "", "", 0, AttestationDraftStatus.REQUESTED);
    }
}
