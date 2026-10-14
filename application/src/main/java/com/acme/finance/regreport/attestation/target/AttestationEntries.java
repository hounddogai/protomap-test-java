package com.acme.finance.regreport.attestation.target;

public final class AttestationEntries {
    private AttestationEntries() {}

    /** Starts a attestation entry in status proposed. */
    public static AttestationEntry newAttestationEntry(String code, String title) {
        return new AttestationEntry(code, title, "", 0, "", "", AttestationEntryStatus.PROPOSED);
    }
}
