package com.acme.finance.regreport.attestation.claim;

public final class AttestationSegments {
    private AttestationSegments() {}

    /** Starts a attestation segment in status proposed. */
    public static AttestationSegment newAttestationSegment(String code, String name) {
        return new AttestationSegment(
                code,
                name,
                0.0,
                0.0,
                "",
                false,
                0,
                "",
                "",
                "",
                AttestationSegmentStatus.PROPOSED);
    }
}
