package com.acme.finance.regreport.attestation.group;

public final class AdaptiveAttestationGroups {
    private AdaptiveAttestationGroups() {}

    /** Starts a adaptive attestation group in status open. */
    public static AdaptiveAttestationGroup newAdaptiveAttestationGroup(String code, String name) {
        return new AdaptiveAttestationGroup(code, name, 0, 0, 0, 0.0, false, 0, 0, AdaptiveAttestationGroupStatus.OPEN);
    }
}
