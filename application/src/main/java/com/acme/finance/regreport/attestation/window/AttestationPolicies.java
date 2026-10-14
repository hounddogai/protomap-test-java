package com.acme.finance.regreport.attestation.window;

public final class AttestationPolicies {
    private AttestationPolicies() {}

    /** Starts a attestation policy in status new. */
    public static AttestationPolicy newAttestationPolicy(String code, String name) {
        return new AttestationPolicy(code, name, "", 0.0, "", "", 0.0, 0, "", "", "", AttestationPolicyStatus.NEW);
    }
}
