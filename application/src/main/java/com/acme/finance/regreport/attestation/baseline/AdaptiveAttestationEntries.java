package com.acme.finance.regreport.attestation.baseline;

public final class AdaptiveAttestationEntries {
    private AdaptiveAttestationEntries() {}

    /** Starts a adaptive attestation entry in status requested. */
    public static AdaptiveAttestationEntry newAdaptiveAttestationEntry(String code, String label) {
        return new AdaptiveAttestationEntry(code, label, 0, "", 0.0, AdaptiveAttestationEntryStatus.REQUESTED);
    }
}
