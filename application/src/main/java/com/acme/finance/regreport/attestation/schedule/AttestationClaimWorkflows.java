package com.acme.finance.regreport.attestation.schedule;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class AttestationClaimWorkflows {
    private AttestationClaimWorkflows() {}

    public static AttestationClaimCoordinator newAttestationClaimCoordinator(AttestationClaimStore store, Clock clock) {
        return new AttestationClaimCoordinator(
                store,
                AttestationClaimRules.defaultAttestationClaimValidator(),
                clock,
                new ArrayList<>(),
                AttestationClaimEngines.defaultAttestationClaimEngine());
    }
}
