package com.acme.finance.regreport.attestation.cycle;

import java.util.ArrayList;

public final class PrimaryAttestationTargets {
    private PrimaryAttestationTargets() {}

    /** Starts a primary attestation target in status idle. */
    public static PrimaryAttestationTarget newPrimaryAttestationTarget(String code, String label) {
        return new PrimaryAttestationTarget(
                code,
                label,
                "",
                0,
                0,
                0,
                0,
                0,
                new ArrayList<>(),
                0.0,
                PrimaryAttestationTargetStatus.IDLE);
    }
}
