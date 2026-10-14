package com.acme.finance.regreport.attestation.allocation;

public final class AttestationManifests {
    private AttestationManifests() {}

    /** Starts a attestation manifest in status requested. */
    public static AttestationManifest newAttestationManifest(String code, String label) {
        return new AttestationManifest(code, label, "", "", "", 0.0, 0.0, AttestationManifestStatus.REQUESTED);
    }
}
