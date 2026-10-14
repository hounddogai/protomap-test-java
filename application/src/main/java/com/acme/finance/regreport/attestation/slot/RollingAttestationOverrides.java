package com.acme.finance.regreport.attestation.slot;

public final class RollingAttestationOverrides {
    private RollingAttestationOverrides() {}

    /** Starts a rolling attestation override in status planned. */
    public static RollingAttestationOverride newRollingAttestationOverride(String code, String name) {
        return new RollingAttestationOverride(
                code,
                name,
                0,
                "",
                "",
                false,
                "",
                "",
                0,
                false,
                0.0,
                RollingAttestationOverrideStatus.PLANNED);
    }
}
