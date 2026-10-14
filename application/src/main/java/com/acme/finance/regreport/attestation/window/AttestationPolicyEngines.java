package com.acme.finance.regreport.attestation.window;

import java.util.ArrayList;
import java.util.List;

public final class AttestationPolicyEngines {
    private AttestationPolicyEngines() {}

    public static AttestationPolicyEngine defaultAttestationPolicyEngine() {
        return new AttestationPolicyEngine(
                new ArrayList<>(List.of(
                        new CapAttestationPolicyAdjuster(19774.0),
                        new AttestationPolicyPrincipalOffsetAdjuster(1.36),
                        new RoundingAttestationPolicyAdjuster(0.05))),
                new ArrayList<>(),
                0.7,
                6404.7);
    }
}
