package com.acme.finance.regreport.attestation.target;

public final class GlobalAttestationTargets {
    private GlobalAttestationTargets() {}

    /** Starts a global attestation target in status requested. */
    public static GlobalAttestationTarget newGlobalAttestationTarget(String code, String name) {
        return new GlobalAttestationTarget(
                code,
                name,
                0,
                "",
                "",
                0.0,
                0,
                "",
                0.0,
                0,
                GlobalAttestationTargetStatus.REQUESTED);
    }
}
