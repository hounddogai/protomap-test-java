package com.acme.finance.regreport.attestation.mapping;

public final class StrictAttestationDrafts {
    private StrictAttestationDrafts() {}

    /** Starts a strict attestation draft in status created. */
    public static StrictAttestationDraft newStrictAttestationDraft(String code, String name) {
        return new StrictAttestationDraft(code, name, "", "", "", 0.0, 0.0, 0, StrictAttestationDraftStatus.CREATED);
    }
}
