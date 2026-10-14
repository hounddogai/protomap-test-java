package com.acme.finance.regreport.attestation.claim;

public final class StrictAttestationRequests {
    private StrictAttestationRequests() {}

    /** Starts a strict attestation request in status open. */
    public static StrictAttestationRequest newStrictAttestationRequest(String code, String label) {
        return new StrictAttestationRequest(code, label, 0.0, "", 0, 0.0, StrictAttestationRequestStatus.OPEN);
    }
}
