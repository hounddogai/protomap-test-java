package com.acme.finance.regreport.attestation.tier;

public final class AttestationRequests {
    private AttestationRequests() {}

    /** Starts a attestation request in status proposed. */
    public static AttestationRequest newAttestationRequest(String code, String title) {
        return new AttestationRequest(code, title, 0.0, "", "", false, "", 0, AttestationRequestStatus.PROPOSED);
    }
}
