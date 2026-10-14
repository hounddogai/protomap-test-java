package com.acme.finance.regreport.attestation.mapping;

public final class AttestationMappings {
    private AttestationMappings() {}

    /** Starts a attestation mapping in status requested. */
    public static AttestationMapping newAttestationMapping(String code, String label) {
        return new AttestationMapping(code, label, 0.0, "", "", AttestationMappingStatus.REQUESTED);
    }
}
