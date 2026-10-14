package com.acme.finance.regreport.attestation.threshold;

import java.util.ArrayList;

public final class AttestationBaselines {
    private AttestationBaselines() {}

    /** Starts a attestation baseline in status created. */
    public static AttestationBaseline newAttestationBaseline(String code, String name) {
        return new AttestationBaseline(
                code,
                name,
                0.0,
                0,
                0,
                "",
                "",
                "",
                new ArrayList<>(),
                AttestationBaselineStatus.CREATED);
    }
}
