package com.acme.finance.regreport.attestation.attestationmetric;

public final class AdaptiveAttestationDigests {
    private AdaptiveAttestationDigests() {}

    /** Starts a adaptive attestation digest in status planned. */
    public static AdaptiveAttestationDigest newAdaptiveAttestationDigest(String code, String title) {
        return new AdaptiveAttestationDigest(
                code,
                title,
                false,
                0,
                0,
                0,
                "",
                "",
                "",
                AdaptiveAttestationDigestStatus.PLANNED);
    }
}
