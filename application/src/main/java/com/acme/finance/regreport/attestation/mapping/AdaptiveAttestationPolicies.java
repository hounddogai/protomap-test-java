package com.acme.finance.regreport.attestation.mapping;

public final class AdaptiveAttestationPolicies {
    private AdaptiveAttestationPolicies() {}

    /** Starts a adaptive attestation policy in status planned. */
    public static AdaptiveAttestationPolicy newAdaptiveAttestationPolicy(String code, String label) {
        return new AdaptiveAttestationPolicy(
                code,
                label,
                "",
                0,
                "",
                0.0,
                "",
                0,
                "",
                "",
                AdaptiveAttestationPolicyStatus.PLANNED);
    }
}
