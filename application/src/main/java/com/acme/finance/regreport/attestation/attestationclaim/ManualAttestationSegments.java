package com.acme.finance.regreport.attestation.attestationclaim;

public final class ManualAttestationSegments {
    private ManualAttestationSegments() {}

    /** Starts a manual attestation segment in status draft. */
    public static ManualAttestationSegment newManualAttestationSegment(String code, String title) {
        return new ManualAttestationSegment(code, title, "", 0, 0.0, ManualAttestationSegmentStatus.DRAFT);
    }
}
