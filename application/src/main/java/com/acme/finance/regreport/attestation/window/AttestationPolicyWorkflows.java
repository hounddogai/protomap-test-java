package com.acme.finance.regreport.attestation.window;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class AttestationPolicyWorkflows {
    private AttestationPolicyWorkflows() {}

    public static AttestationPolicyDesk newAttestationPolicyDesk(AttestationPolicyStore store, Clock clock) {
        return new AttestationPolicyDesk(
                store,
                AttestationPolicyRules.defaultAttestationPolicyValidator(),
                clock,
                new ArrayList<>(),
                AttestationPolicyEngines.defaultAttestationPolicyEngine());
    }
}
