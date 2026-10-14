package com.acme.finance.regreport.attestation.allocation;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class AttestationTargetWorkflows {
    private AttestationTargetWorkflows() {}

    public static AttestationTargetDesk newAttestationTargetDesk(AttestationTargetStore store, Clock clock) {
        return new AttestationTargetDesk(
                store,
                AttestationTargetRules.defaultAttestationTargetValidator(),
                clock,
                new ArrayList<>());
    }
}
